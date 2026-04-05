(ns tangmeifa-mini.pages.profile.page)

(def initial-data
  {:profile {:name "汤美法"
             :title "不務正業的工程师"
             :location "中国杭州"
             :avatar "./avatar.png"
             :tagline "但使灵台澄似鉴，不须蓍草卜行蹊"
             :bio ["但使灵台澄似鉴，不须蓍草卜行蹊"
                   "⚙️  只有一台3D打印机的废柴机械狗"
                   "🕹️  焊接技术老牛的ESP32树莓派玩家"
                   "⌨️  会用Lisp生成Rime输入法皮肤的电脑清灰人"
                   "⛺️  梦想归隐的磨叽老爸"]}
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
            :updatesTitle "最新动态"
            :ideasTitle "灵感与想法"
            :locationPrefix "所在地："
            :viewAllLabel "查看全部"}})

(def hero-section
  [:view {:class "mt-2 overflow-hidden rounded-2xl bg-white"}
   [:view {:class "flex flex-col items-center pt-8 pb-6"}
    [:view {:class "relative"}
     [:image {:class "h-24 w-24 rounded-full border-2 border-white shadow-sm"
              :src "{{profile.avatar}}"
              :mode "aspectFill"}]]
    [:view {:class "mt-4 text-center px-4"}
     [:view {:class "text-xl font-bold text-slate-900"} "{{profile.name}}"]
     [:view {:wx:if "{{profile.title}}"
             :class "mt-1 text-sm text-slate-500"}
      "{{profile.title}}"]
     [:view {:class "mt-6 flex justify-center gap-8"}
      [:view {:wx:for "{{stats}}"
              :wx:key "label"
              :class "flex flex-col items-center"}
       [:text {:class "text-lg font-bold text-slate-900"} "{{item.value}}"]
       [:text {:class "mt-1 text-xs text-slate-500"} "{{item.label}}"]]]]]
   [:view {:class "px-6 pb-6"}
    [:view {:wx:if "{{profile.tagline}}"
            :class "mb-4 text-sm text-slate-600 italic border-l-2 border-slate-200 pl-3"}
     "{{profile.tagline}}"]
    [:view {:wx:if "{{profile.bio}}"
            :class "flex flex-col gap-2"}
     [:view {:wx:for "{{profile.bio}}"
             :wx:key "*this"
             :class "text-sm leading-relaxed text-slate-600"}
      "{{item}}"]]
    [:view {:wx:if "{{profile.location}}"
            :class "mt-5 flex items-center text-xs text-slate-400"}
     "• {{layout.locationPrefix}}{{profile.location}}"]]])

(def actions-section
  [:view {:class "mt-4 flex gap-3"}
   [:view {:wx:for "{{actions}}"
           :wx:key "id"
           :class "flex-1 rounded-xl bg-white border border-slate-200 py-3 text-center active:bg-slate-50"
           :bindtap "handleAction"
           :data-action "{{item.id}}"
           :data-label "{{item.label}}"}
    [:text {:class "text-sm font-medium text-slate-700"} "{{item.label}}"]]])

(def updates-section
  [:view {:wx:if "{{updates.length}}"
          :class "mt-6"}
   [:view {:class "mb-3 flex items-center px-1"}
    [:text {:class "text-base font-bold text-slate-900"} "{{layout.updatesTitle}}"]]
   [:view {:class "flex flex-col gap-3"}
    [:block {:wx:for "{{updates}}"
             :wx:key "id"}
     [:view {:class "rounded-2xl bg-white p-4"}
      [:view {:class "flex items-start justify-between"}
       [:view {:class "flex-1 pr-4"}
        [:view {:class "text-base font-medium text-slate-900"} "{{item.title}}"]
        [:view {:class "mt-1 text-sm leading-relaxed text-slate-500"} "{{item.detail}}"]]
       [:view {:class "text-xs text-slate-400"}
        "{{item.timestamp}}"]]]]]])

(def ideas-section
  [:view {:wx:if "{{ideas.length}}"
          :class "mt-6"}
   [:view {:class "mb-3 flex items-center justify-between px-1"}
    [:text {:class "text-base font-bold text-slate-900"} "{{layout.ideasTitle}}"]
    [:text {:wx:if "{{ideas.length > 3}}"
            :class "text-sm text-blue-500 active:opacity-80"
            :bindtap "handleAction"
            :data-action "view-all"}
     "{{layout.viewAllLabel}}"]]
   [:view {:class "flex flex-col gap-3"}
    [:block {:wx:for "{{ideas}}"
             :wx:key "id"}
     [:view {:class "rounded-2xl bg-white p-4 active:bg-slate-50"
             :bindtap "handleIdeaTap"
             :data-title "{{item.title}}"}
      [:view {:class "flex items-center justify-between mb-2"}
       [:text {:class "text-base font-medium text-slate-900"} "{{item.title}}"]
       [:text {:class "rounded bg-blue-50 px-2 py-0.5 text-xs text-blue-600"} "{{item.status}}"]]
      [:view {:class "text-sm leading-relaxed text-slate-500 mb-3"} "{{item.description}}"]
      [:view {:class "flex flex-wrap gap-2 mb-3"}
       [:text {:wx:for "{{item.tags}}"
               :wx:key "*this"
               :class "rounded bg-slate-100 px-2 py-0.5 text-xs text-slate-600"}
        "{{item}}"]]
      [:view {:class "flex items-center text-xs text-slate-400"}
       "{{item.updated}}"]]]]])

(def page-template
  [:scroll-view {:class "min-h-screen bg-[#f7f8fa] px-4 py-4 pb-12"
                 :scroll-y true}
   hero-section
   actions-section
   updates-section
   ideas-section])