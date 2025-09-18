interface StatItem {
  label: string
  value: number
}

interface QuickAction {
  id: string
  label: string
}

interface IdeaItem {
  id: string
  title: string
  description: string
  status: string
  tags: string[]
  updated: string
}

interface UpdateItem {
  id: string
  title: string
  detail: string
  timestamp: string
}

interface PageData {
  profile: {
    name: string
    title: string
    location: string
    avatar: string
    bio: string
    tagline: string
  }
  stats: StatItem[]
  actions: QuickAction[]
  ideas: IdeaItem[]
  updates: UpdateItem[]
}

Page<PageData>({
  data: {
    profile: {
      name: '湯美法',
      title: '好奇心驅動的創造者',
      location: '中國杭州',
      avatar: 'https://github.com/mayphus.png',
      tagline: '但使靈臺澄似鑑，不須蓍草卜行蹊',
      bio: '專精於跨領域整合的工程師，連結軟體、硬體與智能系統，打造實用且有溫度的解決方案。',
    },
    stats: [
      { label: '專注領域', value: 4 },
      { label: '探索主題', value: 4 },
      { label: '創客興趣', value: 4 },
    ],
    actions: [
      { id: 'read-story', label: '閱讀我的故事' },
      { id: 'explore-work', label: '探索近期作品' },
      { id: 'connect', label: '與我交流' },
    ],
    ideas: [
      {
        id: 'idea-digital-products',
        title: '打造實用的數位體驗',
        description: '將複雜邏輯轉化為直覺流程，設計溫度與效率兼具的應用介面。',
        status: '專注領域',
        tags: ['軟體', '產品'],
        updated: '持續進行中',
      },
      {
        id: 'idea-smart-devices',
        title: '組裝智慧小裝置',
        description: '讓電子元件能感知世界、回應需求，為日常情境注入智能互動。',
        status: '專注領域',
        tags: ['硬體', '物聯網'],
        updated: '持續進行中',
      },
      {
        id: 'idea-mechanical-design',
        title: '機械設計與製造',
        description: '從CAD建模到CNC與3D列印，以精密結構支撐完整的產品實作。',
        status: '專注領域',
        tags: ['機械', '製造'],
        updated: '持續進行中',
      },
      {
        id: 'idea-smart-home',
        title: '智能家居自動化',
        description: '結合感測與連網技術，打造既舒適又節能的智慧生活情境。',
        status: '專注領域',
        tags: ['自動化', '居家'],
        updated: '持續進行中',
      },
    ],
    updates: [
      {
        id: 'update-edge-ml',
        title: '邊緣機器學習實驗',
        detail: '研究嵌入式系統中的ML推論，打造即時回應的感測網路。',
        timestamp: '探索中',
      },
      {
        id: 'update-smart-home',
        title: '永續智能家居流程',
        detail: '規劃兼顧舒適與節能的自動化腳本，讓科技貼近生活節奏。',
        timestamp: '進行中',
      },
      {
        id: 'update-maker-community',
        title: '開源硬體分享',
        detail: '整理裝置製作筆記與工具經驗，回饋給創客社群。',
        timestamp: '社群',
      },
    ],
  },

  handleAction(event) {
    const action = event.currentTarget.dataset.action as string | undefined
    const label = event.currentTarget.dataset.label as string | undefined
    if (!action)
      return

    wx.showToast({
      title: label ? `前往：${label}` : `操作-${action}`,
      icon: 'none',
    })
  },

  handleIdeaTap(event) {
    const title = event.currentTarget.dataset.title as string | undefined
    if (!title)
      return

    wx.showToast({
      title: `打開：${title}`,
      icon: 'none',
    })
  },
})
