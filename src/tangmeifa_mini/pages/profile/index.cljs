(ns tangmeifa-mini.pages.profile.index
  (:require [tangmeifa-mini.pages.profile.page :as page]))

(defn resolve-grid-template [count]
  (cond
    (<= count 1) "repeat(1, minmax(0, 1fr))"
    (= count 2) "repeat(2, minmax(0, 1fr))"
    (= count 4) "repeat(2, minmax(0, 1fr))"
    :else "repeat(3, minmax(0, 1fr))"))

(defn update-layout [this]
  (let [stats (aget (.-data this) "stats")
        count (if (array? stats) (.-length stats) 0)
        template (resolve-grid-template count)]
    (.setData this (clj->js {"layout.statsTemplate" template}))))

(defn handle-action [event]
  (let [action (.. event -currentTarget -dataset -action)
        label (.. event -currentTarget -dataset -label)]
    (when action
      (js/wx.showToast (clj->js {:title (if label (str "前往：" label) (str "操作-" action))
                                 :icon "none"})))))

(defn handle-idea-tap [event]
  (let [title (.. event -currentTarget -dataset -title)]
    (when title
      (js/wx.showToast (clj->js {:title (str "打开：" title)
                                 :icon "none"})))))

(defn init []
   (js/Page
   (clj->js
    {:data page/initial-data
     :onLoad (fn [] (this-as this (update-layout this)))
     :handleAction handle-action
     :handleIdeaTap handle-idea-tap})))

(init)
