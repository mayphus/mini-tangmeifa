(ns tangmeifa-mini.pages.profile.page)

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

(def hero-section
  [:view {:class "mt-4 rounded-[40rpx] border border-slate-100 bg-white p-5"}
   [:view {:class "flex flex-col items-center"}
    [:view {:class "relative"}
     [:image {:class "h-28 w-28 rounded-full border-4 border-slate-50"
              :src "{{profile.avatar}}"
              :mode "aspectFill"}]
     [:view {:class "absolute bottom-1 right-1 h-6 w-6 rounded-full border-2 border-white bg-green-400"}]]
    [:view {:class "mt-4 text-center"}
     [:view {:class "text-2xl font-bold tracking-tight text-slate-900"} "{{profile.name}}"]
     [:view {:wx:if "{{profile.title}}"
             :class "mt-1 text-sm font-medium text-slate-500"}
      "{{profile.title}}"]
     [:view {:class "mt-4 flex flex-wrap justify-center gap-2"}
      [:view {:wx:for "{{stats}}"
              :wx:key "label"
              :class "rounded-full bg-slate-100 px-3 py-1"}
       [:text {:class "text-xs font-semibold text-slate-700"} "{{item.value}}"]
       [:text {:class "ml-1 text-[20rpx] text-slate-500"} "{{item.label}}"]]]]]
   [:view {:class "mt-5 border-t border-slate-50 pt-5"}
    [:view {:wx:if "{{profile.tagline}}"
            :class "mb-4 text-center text-sm italic text-slate-600"}
     "\"{{profile.tagline}}\""]
    [:view {:wx:if "{{profile.bio}}"
            :class "text-xs leading-relaxed text-slate-500 text-justify"}
     "{{profile.bio}}"]
    [:view {:wx:if "{{profile.location}}"
            :class "mt-4 flex items-center justify-center text-[22rpx] text-slate-400"}
     [:view {:class "mr-1 h-2 w-2 rounded-full bg-slate-300"}]
     "{{layout.locationPrefix}}{{profile.location}}"]]])

(def actions-section
  [:view {:class "mt-5 flex gap-3"}
   [:view {:wx:for "{{actions}}"
           :wx:key "id"
           :class "flex-1 rounded-2xl border border-slate-100 bg-white py-3 text-center"
           :bindtap "handleAction"
           :data-action "{{item.id}}"
           :data-label "{{item.label}}"}
    [:view {:class "text-xs font-medium text-slate-700"} "{{item.label}}"]]])

(def updates-section
  [:view {:wx:if "{{updates.length}}"
          :class "mt-7"}
   [:view {:class "mb-3 flex items-center justify-between px-1"}
    [:text {:class "text-lg font-bold text-slate-900"} "{{layout.updatesTitle}}"]
    [:view {:class "h-1 w-12 rounded-full bg-slate-200"}]]
   [:view {:class "flex flex-col gap-4"}
    [:block {:wx:for "{{updates}}"
             :wx:key "id"}
     [:view {:class "rounded-2xl border border-slate-100 bg-white p-4"}
      [:view {:class "flex items-start justify-between gap-3"}
       [:view {:class "flex-1"}
        [:view {:class "text-sm font-bold text-slate-800"} "{{item.title}}"]
        [:view {:class "mt-1 text-xs leading-relaxed text-slate-500"} "{{item.detail}}"]]
       [:view {:class "rounded-lg bg-slate-50 px-2 py-1 text-[20rpx] font-medium text-slate-400"}
        "{{item.timestamp}}"]]]]]])

(def ideas-section
  [:view {:wx:if "{{ideas.length}}"
          :class "mt-7"}
   [:view {:class "mb-3 flex items-center justify-between px-1"}
    [:text {:class "text-lg font-bold text-slate-900"} "{{layout.ideasTitle}}"]
    [:text {:wx:if "{{ideas.length > 3}}"
            :class "text-xs font-medium text-blue-500"
            :bindtap "handleAction"
            :data-action "view-all"}
     "{{layout.viewAllLabel}}"]]
   [:view {:class "flex flex-col gap-4"}
    [:block {:wx:for "{{ideas}}"
             :wx:key "id"}
     [:view {:class "overflow-hidden rounded-2xl border border-slate-100 bg-white"
             :bindtap "handleIdeaTap"
             :data-title "{{item.title}}"}
      [:view {:class "border-l-4 border-slate-800 p-4"}
       [:view {:class "flex items-center justify-between"}
        [:text {:class "text-base font-bold text-slate-800"} "{{item.title}}"]
        [:text {:class "text-[20rpx] font-bold uppercase tracking-wider text-slate-400"} "{{item.status}}"]]
       [:view {:class "mt-2 text-xs leading-relaxed text-slate-500"} "{{item.description}}"]
       [:view {:class "mt-4 flex flex-wrap gap-2"}
        [:text {:wx:for "{{item.tags}}"
                :wx:key "*this"
                :class "rounded-md bg-slate-50 px-2 py-0.5 text-[20rpx] font-medium text-slate-500"}
         "#{{item}}"]]
       [:view {:class "mt-4 flex items-center justify-between border-t border-slate-50 pt-3"}
        [:view {:class "text-[20rpx] text-slate-300"} "{{item.updated}}"]
        [:view {:class "flex h-4 w-4 items-center justify-center rounded-full bg-slate-50"}
         [:view {:class "h-1 w-1 rounded-full bg-slate-300"}]]]]]]]])

(def page-template
  [:scroll-view {:class "min-h-screen bg-slate-50 px-3 pb-10"
                 :scroll-y true}
   hero-section
   actions-section
   updates-section
   ideas-section])
