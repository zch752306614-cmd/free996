/**
 * 动态路由预留
 * 登录后根据权限动态注入
 */
export const dynamicRoutes = []

/**
 * 将动态路由注册到 Router 实例
 * @param {import('vue-router').Router} router
 * @param {Array} routes
 */
export function registerDynamicRoutes(router, routes = dynamicRoutes) {
  routes.forEach(route => {
    router.addRoute(route)
  })
}

/**
 * 重置动态路由（退出登录时调用）
 * @param {import('vue-router').Router} router
 */
export function resetDynamicRoutes(router) {
  dynamicRoutes.forEach(route => {
    if (route.name) {
      router.removeRoute(route.name)
    }
  })
}
