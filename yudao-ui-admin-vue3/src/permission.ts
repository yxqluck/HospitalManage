import router from './router'
import type { RouteLocationNormalized } from 'vue-router'
import { getAccessToken } from '@/utils/auth'
import { useTitle } from '@/hooks/web/useTitle'
import { useNProgress } from '@/hooks/web/useNProgress'
import { usePageLoading } from '@/hooks/web/usePageLoading'
import { useUserStoreWithOut } from '@/store/modules/user'
import { usePermissionStoreWithOut } from '@/store/modules/permission'

const { start, done } = useNProgress()

const { loadStart, loadDone } = usePageLoading()

// 路由不重定向白名单
const whiteList = ['/login']

const canAccessRoute = (to: RouteLocationNormalized) => {
  const userStore = useUserStoreWithOut()
  const requiredRoles = to.meta?.roles as string[] | undefined
  if (requiredRoles?.length) {
    const roleMatched = userStore.roles.some(
      (role) => role === 'super_admin' || requiredRoles.includes(role)
    )
    if (!roleMatched) {
      return false
    }
  }

  const requiredPermissions = to.meta?.permissions as string[] | undefined
  if (requiredPermissions?.length) {
    const permissionMatched =
      userStore.permissions.has('*:*:*') ||
      requiredPermissions.some((permission) => userStore.permissions.has(permission))
    if (!permissionMatched) {
      return false
    }
  }

  return true
}

// 路由加载前：token 校验 + 用户信息 / 菜单初始化 + 页面权限判断
router.beforeEach(async (to, _from, next) => {
  start()
  loadStart()

  if (!getAccessToken()) {
    if (whiteList.includes(to.path)) {
      next()
    } else {
      next(`/login?redirect=${encodeURIComponent(to.fullPath)}`)
    }
    return
  }

  if (to.path === '/login') {
    next({ path: '/' })
    return
  }

  const userStore = useUserStoreWithOut()
  if (!userStore.getIsSetUser) {
    try {
      await userStore.getInfo()
    } catch {
      userStore.clearSession()
      next(`/login?redirect=${encodeURIComponent(to.fullPath)}`)
      return
    }
  }

  const permissionStore = usePermissionStoreWithOut()
  if (!permissionStore.getRouters.length) {
    permissionStore.generateRoutes()
  }

  if (!canAccessRoute(to)) {
    next('/403')
    return
  }

  next()
})

router.afterEach((to, _from, failure) => {
  if (!failure) {
    useTitle((to.meta.title as string) || '')
  }
  done()
  loadDone()
})

router.onError(() => {
  done()
  loadDone()
})
