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
  }
  stats: StatItem[]
  actions: QuickAction[]
  ideas: IdeaItem[]
  updates: UpdateItem[]
}

Page<PageData>({
  data: {
    profile: {
      name: 'Ada Lovelace',
      title: 'Product Strategist',
      location: 'London, UK',
      avatar: 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&w=200&q=80',
      bio: 'Helping teams turn raw sparks into validated product bets with a repeatable discovery rhythm.',
    },
    stats: [
      { label: 'Ideas shared', value: 24 },
      { label: 'Active projects', value: 6 },
      { label: 'Supporters', value: 128 },
    ],
    actions: [
      { id: 'add-idea', label: 'Add idea' },
      { id: 'share-profile', label: 'Share profile' },
      { id: 'schedule-sync', label: 'Schedule sync' },
    ],
    ideas: [
      {
        id: 'idea-async-rooms',
        title: 'Async brainstorm rooms',
        description: 'Lightweight rooms for time-shifted ideation with auto summaries and prompts.',
        status: 'In validation',
        tags: ['collaboration', 'research'],
        updated: 'Updated 2d ago',
      },
      {
        id: 'idea-signal-board',
        title: 'Signal tracking board',
        description: 'Single view to track market signals, user quotes, and reference material per bet.',
        status: 'Prototype ready',
        tags: ['insights', 'ops'],
        updated: 'Updated 5d ago',
      },
    ],
    updates: [
      {
        id: 'update-workshop',
        title: 'Workshop retrospective ready',
        detail: 'Compiled facilitator notes and opportunity map from cohort discovery session.',
        timestamp: 'Mar 12',
      },
      {
        id: 'update-pilot',
        title: 'Pilot kickoff planned',
        detail: 'Confirmed stakeholders, mapped success metrics, and drafted onboarding outline.',
        timestamp: 'Mar 8',
      },
    ],
  },

  handleAction(event) {
    const action = event.currentTarget.dataset.action as string | undefined
    if (!action)
      return

    wx.showToast({
      title: `Action-${action}`,
      icon: 'none',
    })
  },

  handleIdeaTap(event) {
    const title = event.currentTarget.dataset.title as string | undefined
    if (!title)
      return

    wx.showToast({
      title: `Open-${title}`,
      icon: 'none',
    })
  },
})
