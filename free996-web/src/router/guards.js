import { useSystemStore } from '@/stores/system'

/**
 * 路由守卫
 */
export function setupRouterGuard(router) {
  router.beforeEach((to, _from, next) => {
    const systemStore = useSystemStore()
    systemStore.setPageLoading(true)

    if (to.meta?.title) {
      document.title = `${to.meta.title} - ${systemStore.appTitle}`
    }

    next()
  })

  router.afterEach(() => {
    const systemStore = useSystemStore()
    systemStore.setPageLoading(false)
  })
}
