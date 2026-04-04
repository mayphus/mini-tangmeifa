(ns mini-tangmeifa-lisp.pages.profile.index)

(def initial-data
  {:profile {:name "汤美法"
             :title "好奇心驱动的创造者"
             :location "中国杭州"
             :avatar "./avatar.png"
             :tagline "但使灵台澄似鉴，不须蓍草卜行蹊"
             :bio "专精于跨领域整合的工程师，连接软件、硬件与智能系统，打造实用且有温度的解决方案。"}
   :stats [{:label "想法" :value 4}
           {:label "探索主题" :value 4}
           {:label "创客兴趣" :value 4}]
   :actions [{:id "read-story" :label "阅读我的故事"}
             {:id "explore-work" :label "探索近期作品"}
             {:id "connect" :label "与我交流"}]
   :ideas [{:id "idea-digital-products"
            :title "打造实用的数字体验"
            :description "将复杂逻辑转化为直觉流程，设计兼具温度与效率的应用界面。"
            :status "想法"
            :tags ["软件" "产品"]
            :updated "持续进行中"}
           {:id "idea-smart-devices"
            :title "组装智慧小装置"
            :description "让电子元件能感知世界、回应需求，为日常情境注入智能互动。"
            :status "想法"
            :tags ["硬件" "物联网"]
            :updated "持续进行中"}
           {:id "idea-mechanical-design"
            :title "机械设计与制造"
            :description "从CAD建模到CNC与3D打印，以精密结构支撑完整的产品实现。"
            :status "想法"
            :tags ["机械" "制造"]
            :updated "持续进行中"}
           {:id "idea-smart-home"
            :title "智能家居自动化"
            :description "结合感测与联网技术，打造既舒适又节能的智慧生活情境。"
            :status "想法"
            :tags ["自动化" "居家"]
            :updated "持续进行中"}]
   :updates [{:id "update-edge-ml"
              :title "边缘机器学习实验"
              :detail "研究嵌入式系统中的ML推理，打造即时响应的感测网络。"
              :timestamp "探索中"}
             {:id "update-smart-home"
              :title "永续智能家居流程"
              :detail "规划兼顾舒适与节能的自动化脚本，让科技贴近生活节奏。"
              :timestamp "进行中"}
             {:id "update-wechat-mini-program"
              :title "微信小程序开发"
              :detail "设计并实现实用的微信小程序。"
              :timestamp "进行中"}]
   :layout {:statsTemplate "repeat(1, minmax(0, 1fr))"
            :updatesTitle "更新"
            :ideasTitle "想法"
            :locationPrefix "所在地："
            :viewAllLabel "查看全部"}})

(defn resolve-grid-template [count]
  (cond
    (<= count 1) "repeat(1, minmax(0, 1fr))"
    (= count 2) "repeat(2, minmax(0, 1fr))"
    (= count 4) "repeat(2, minmax(0, 1fr))"
    :else "repeat(3, minmax(0, 1fr))"))

(defn update-layout [this]
  (let [stats (aget (.-data this) "stats")
        count (.-length stats)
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
    {:data initial-data
     :onLoad (fn [] (this-as this (update-layout this)))
     :handleAction handle-action
     :handleIdeaTap handle-idea-tap})))

(init)
