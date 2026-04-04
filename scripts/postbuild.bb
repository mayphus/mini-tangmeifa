#!/usr/bin/env bb

(require '[clojure.java.io :as io]
         '[clojure.string :as str])

(def dist-dir "dist")
(def src-profile-dir (str dist-dir "/pages/profile"))
(def original-src "/Users/mayphus/workspace/mini-tangmeifa_old/src")

;; --- 1. JS Fixes (Strip IIFE) ---
(defn fix-js [path]
  (when (.exists (io/file path))
    (println "Fixing JS:" path)
    (let [content (slurp path)
          fixed (cond
                  (str/starts-with? content "(function(){")
                  (let [inner (-> content
                                  (str/replace #"^\(function\(\)\{" "")
                                  (str/replace #"\}\)\.call\(this\);$" "")
                                  (str/trim))]
                    (println "  Stripped IIFE wrapper.")
                    inner)
                  :else
                  (do
                    (println "  No IIFE wrapper found at start. Skipping.")
                    content))]
      (spit path fixed))))

;; --- 2. CSS Fixes (Tailwind -> WXSS) ---
(defn fix-wxss [path]
  (when (.exists (io/file path))
    (println "Fixing WXSS:" path)
    (let [content (slurp path)
          ;; 1. Remove comments FIRST to avoid corruption
          no-comments (str/replace content #"(?s)/\*.*?\*/" "")
          ;; 2. Replace universal selector (only if not part of a comment)
          fixed (-> no-comments
                    (str/replace #"\*(?=[,\s\{])" "view,text,scroll-view,image,button,input,textarea")
                    (str/replace #"\\." "_")
                    (str/replace #"\\ " " ")
                    (str/replace #"([0-9.]+)\s*/\s*([0-9.]+)" "$1 $2")
                    (str/replace #" / " " "))]
      (spit path fixed))))

;; --- 3. Asset Copying ---
(defn copy-assets []
  (println "Copying assets...")
  (io/make-parents (io/file src-profile-dir "index.wxml"))
  (io/copy (io/file original-src "pages/profile/index.wxml") (io/file src-profile-dir "index.wxml"))
  (io/copy (io/file original-src "pages/profile/avatar.png") (io/file src-profile-dir "avatar.png"))
  (spit (io/file src-profile-dir "index.wxss") "@import '../../app.wxss';")
  (doseq [f ["app.json" "sitemap.json" "theme.json"]]
    (io/copy (io/file original-src f) (io/file dist-dir f)))
  (io/copy (io/file "project.config.json") (io/file dist-dir "project.config.json")))

;; --- Execution ---
(try
  (copy-assets)
  (fix-js (str dist-dir "/app.js"))
  (fix-js (str dist-dir "/pages/profile/index.js"))
  (fix-wxss (str dist-dir "/app.wxss"))
  (println "Post-build completed successfully!")
  (catch Exception e
    (println "Error in postbuild:" (.getMessage e))
    (System/exit 1)))
