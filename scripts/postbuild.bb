#!/usr/bin/env bb

(require '[clojure.java.io :as io]
         '[clojure.string :as str]
         '[tangmeifa-mini.pages.profile.page :as profile-page])

(def dist-dir "dist")
(def src-profile-dir (str dist-dir "/pages/profile"))
(def static-src "src/static")

(def color-rewrites
  {"rgb(241 245 249 var(--tw-border-opacity, 1))" "rgb(241, 245, 249)"
   "rgb(248 250 252 var(--tw-border-opacity, 1))" "rgb(248, 250, 252)"
   "rgb(30 41 59 var(--tw-border-opacity, 1))" "rgb(30, 41, 59)"
   "rgb(255 255 255 var(--tw-border-opacity, 1))" "rgb(255, 255, 255)"
   "rgb(74 222 128 var(--tw-bg-opacity, 1))" "rgb(74, 222, 128)"
   "rgb(241 245 249 var(--tw-bg-opacity, 1))" "rgb(241, 245, 249)"
   "rgb(226 232 240 var(--tw-bg-opacity, 1))" "rgb(226, 232, 240)"
   "rgb(203 213 225 var(--tw-bg-opacity, 1))" "rgb(203, 213, 225)"
   "rgb(248 250 252 var(--tw-bg-opacity, 1))" "rgb(248, 250, 252)"
   "rgb(255 255 255 var(--tw-bg-opacity, 1))" "rgb(255, 255, 255)"
   "rgb(59 130 246 var(--tw-text-opacity, 1))" "rgb(59, 130, 246)"
   "rgb(203 213 225 var(--tw-text-opacity, 1))" "rgb(203, 213, 225)"
   "rgb(148 163 184 var(--tw-text-opacity, 1))" "rgb(148, 163, 184)"
   "rgb(100 116 139 var(--tw-text-opacity, 1))" "rgb(100, 116, 139)"
   "rgb(71 85 105 var(--tw-text-opacity, 1))" "rgb(71, 85, 105)"
   "rgb(51 65 85 var(--tw-text-opacity, 1))" "rgb(51, 65, 85)"
   "rgb(30 41 59 var(--tw-text-opacity, 1))" "rgb(30, 41, 59)"
   "rgb(15 23 42 var(--tw-text-opacity, 1))" "rgb(15, 23, 42)"})

(defn attr-name [k]
  (if-let [ns-part (namespace k)]
    (str ns-part ":" (name k))
    (name k)))

(defn escape-attr [value]
  (let [v (str value)]
    (if (and (str/starts-with? v "{{") (str/ends-with? v "}}"))
      v
      (-> v
          (str/replace "&" "&amp;")
          (str/replace "\"" "&quot;")
          (str/replace "<" "&lt;")
          (str/replace ">" "&gt;")))))

(defn render-attrs [attrs]
  (if (seq attrs)
    (str " "
         (str/join
          " "
          (map (fn [[k v]]
                 (str (attr-name k) "=\"" (escape-attr (if (boolean? v)
                                                        (if v "true" "false")
                                                        v)) "\""))
               attrs)))
    ""))

(declare render-node)

(defn render-children [children indent]
  (str/join "\n" (map #(render-node % indent) children)))

(defn render-element [[tag & body] indent]
  (let [[attrs children] (if (map? (first body))
                           [(first body) (rest body)]
                           [nil body])
        tag-name (name tag)
        pad (apply str (repeat indent "  "))
        attrs-str (render-attrs attrs)]
    (if (seq children)
      (let [rendered-children (render-children children (inc indent))]
        (str pad "<" tag-name attrs-str ">\n"
             rendered-children "\n"
             pad "</" tag-name ">"))
      (str pad "<" tag-name attrs-str "></" tag-name ">"))))

(defn render-node [node indent]
  (cond
    (vector? node) (render-element node indent)
    (seq? node) (render-children node indent)
    (nil? node) ""
    :else (str (apply str (repeat indent "  ")) node)))

(defn render-wxml [tree]
  (str (render-node tree 0) "\n"))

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
          no-comments (str/replace content #"(?s)/\*.*?\*/" "")
          lines (str/split-lines no-comments)
          filtered-lines (loop [[line & more] lines
                                skipping? false
                                acc []]
                           (if (nil? line)
                             acc
                             (cond
                               (and skipping? (= "}" (str/trim line)))
                               (recur more false acc)

                               skipping?
                               (recur more true acc)

                               (or (= "view,text,scroll-view,image,button,input,textarea, ::before, ::after {" (str/trim line))
                                   (= "::backdrop {" (str/trim line)))
                               (recur more true acc)

                               (re-find #"^\s*--tw-" line)
                               (recur more false acc)

                               :else
                               (recur more false (conj acc line)))))
          cleaned (-> (str/join "\n" filtered-lines)
                      (str/replace #"(?m)^\s*--tw-(?:bg|text|border)-opacity:\s*1;\s*\n?" "")
                      (str/replace #"(?ms)\.space-y-4 > :not\(\[hidden\]\) ~ :not\(\[hidden\]\) \{.*?\}" ".space-y-4 > :not([hidden]) ~ :not([hidden]) {\n  margin-top: 32rpx;\n}")
                      (str/replace #"(?ms)\.shadow-md\s*\{.*?\}" ".shadow-md {\n  box-shadow: 0 12rpx 24rpx rgba(0, 0, 0, 0.12);\n}")
                      (str/replace #"(?ms)\.shadow-sm\s*\{.*?\}" ".shadow-sm {\n  box-shadow: 0 6rpx 16rpx rgba(0, 0, 0, 0.08);\n}"))
          no-vars (reduce-kv (fn [acc from to] (str/replace acc from to)) cleaned color-rewrites)
          fixed (-> no-vars
                    (str/replace #"(?m)^--tw-[^\n]*\n?" "")
                    (str/replace "view,text,scroll-view,image,button,input,textarea, ::before, ::after {\n}\n" "")
                    (str/replace #"(?m)^\s*\*\s*(?=[,\{])" "view,text,scroll-view,image,button,input,textarea")
                    (str/replace #"\\." "_")
                    (str/replace #"\\ " " ")
                    (str/replace #"([0-9.]+)\s*/\s*([0-9.]+)" "$1 $2")
                    (str/replace #" / " " ")
                    (str/replace #"(?m)^\s*$\n" ""))]
      (spit path (str fixed "\n")))))

;; --- 3. Asset Copying ---
(defn copy-assets []
  (println "Copying assets...")
  (io/make-parents (io/file src-profile-dir "index.wxml"))
  (spit (io/file src-profile-dir "index.wxml") (render-wxml profile-page/page-template))
  (io/copy (io/file static-src "pages/profile/avatar.png") (io/file src-profile-dir "avatar.png"))
  (spit (io/file src-profile-dir "index.wxss") "@import '../../app.wxss';")
  (doseq [f ["app.json" "sitemap.json" "theme.json"]]
    (io/copy (io/file static-src f) (io/file dist-dir f)))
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
