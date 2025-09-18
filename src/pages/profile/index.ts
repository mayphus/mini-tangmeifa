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

interface LayoutConfig {
  statsTemplate: string
  actionsTemplate: string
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
  layout: LayoutConfig
}

Page<PageData>({
  data: {
    profile: {
      name: '汤美法',
      title: '好奇心驱动的创造者',
      location: '中国杭州',
      avatar: 'https://github.com/mayphus.png',
      tagline: '但使灵台澄似鉴，不须蓍草卜行蹊',
      bio: '专精于跨领域整合的工程师，连接软件、硬件与智能系统，打造实用且有温度的解决方案。',
    },
    stats: [
      { label: '专注领域', value: 4 },
      { label: '探索主题', value: 4 },
      { label: '创客兴趣', value: 4 },
    ],
    actions: [
      { id: 'read-story', label: '阅读我的故事' },
      { id: 'explore-work', label: '探索近期作品' },
      { id: 'connect', label: '与我交流' },
    ],
    ideas: [
      {
        id: 'idea-digital-products',
        title: '打造实用的数字体验',
        description: '将复杂逻辑转化为直觉流程，设计兼具温度与效率的应用界面。',
        status: '专注领域',
        tags: ['软件', '产品'],
        updated: '持续进行中',
      },
      {
        id: 'idea-smart-devices',
        title: '组装智慧小装置',
        description: '让电子元件能感知世界、回应需求，为日常情境注入智能互动。',
        status: '专注领域',
        tags: ['硬件', '物联网'],
        updated: '持续进行中',
      },
      {
        id: 'idea-mechanical-design',
        title: '机械设计与制造',
        description: '从CAD建模到CNC与3D打印，以精密结构支撑完整的产品实现。',
        status: '专注领域',
        tags: ['机械', '制造'],
        updated: '持续进行中',
      },
      {
        id: 'idea-smart-home',
        title: '智能家居自动化',
        description: '结合感测与联网技术，打造既舒适又节能的智慧生活情境。',
        status: '专注领域',
        tags: ['自动化', '居家'],
        updated: '持续进行中',
      },
    ],
    updates: [
      {
        id: 'update-edge-ml',
        title: '边缘机器学习实验',
        detail: '研究嵌入式系统中的ML推理，打造即时响应的感测网络。',
        timestamp: '探索中',
      },
      {
        id: 'update-smart-home',
        title: '永续智能家居流程',
        detail: '规划兼顾舒适与节能的自动化脚本，让科技贴近生活节奏。',
        timestamp: '进行中',
      },
      {
        id: 'update-maker-community',
        title: '开源硬件分享',
        detail: '整理装置制作笔记与工具经验，回馈给创客社区。',
        timestamp: '社区',
      },
    ],
    layout: {
      statsTemplate: 'repeat(1, minmax(0, 1fr))',
      actionsTemplate: 'repeat(1, minmax(0, 1fr))',
    },
  },

  onLoad() {
    this.updateLayout()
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
      title: `打开：${title}`,
      icon: 'none',
    })
  },

  updateLayout() {
    const statsTemplate = this.resolveGridTemplate(this.data.stats?.length ?? 0)
    const actionsTemplate = this.resolveGridTemplate(this.data.actions?.length ?? 0)

    this.setData({
      'layout.statsTemplate': statsTemplate,
      'layout.actionsTemplate': actionsTemplate,
    })
  },

  resolveGridTemplate(count: number): string {
    if (count <= 1)
      return 'repeat(1, minmax(0, 1fr))'
    if (count === 2)
      return 'repeat(2, minmax(0, 1fr))'
    if (count === 4)
      return 'repeat(2, minmax(0, 1fr))'
    return 'repeat(3, minmax(0, 1fr))'
  },
})
