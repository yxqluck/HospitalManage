import { defineStore } from 'pinia'
import type { RouteMeta } from 'vue-router'
import { store } from '@/store'
import { cloneDeep } from 'lodash-es'
import remainingRouter from '@/router/modules/remaining'
import { useUserStoreWithOut } from './user'

export interface PermissionState {
  routers: AppRouteRecordRaw[]
  addRouters: AppRouteRecordRaw[]
  menuTabRouters: AppRouteRecordRaw[]
  menuRootPath: string
}

const hasRouteAuth = (meta: RouteMeta, roles: string[], permissions: Set<string>): boolean => {
  const requiredRoles = meta.roles
  if (requiredRoles?.length) {
    const roleMatched = roles.some((role) => role === 'super_admin' || requiredRoles.includes(role))
    if (!roleMatched) {
      return false
    }
  }

  const requiredPermissions = meta.permissions
  if (requiredPermissions?.length) {
    const permissionMatched =
      permissions.has('*:*:*') ||
      requiredPermissions.some((permission) => permissions.has(permission))
    if (!permissionMatched) {
      return false
    }
  }

  return true
}

const filterRoutes = (
  routes: AppRouteRecordRaw[],
  roles: string[],
  permissions: Set<string>
): AppRouteRecordRaw[] => {
  return routes.reduce<AppRouteRecordRaw[]>((result, route) => {
    // 登录、403、redirect 等隐藏路由必须保留，否则路由跳转会坏掉
    if (route.meta?.hidden) {
      result.push(route)
      return result
    }

    const children = route.children
      ? filterRoutes(route.children, roles, permissions)
      : undefined
    const visibleChildren = children?.filter((child) => !child.meta?.hidden) ?? []
    const selfAllowed = hasRouteAuth(route.meta ?? {}, roles, permissions)

    // 父级本身没有权限，但还有有权限的子路由，保留父级用于展示子菜单
    if (selfAllowed || visibleChildren.length > 0) {
      result.push({
        ...route,
        children
      })
    }

    return result
  }, [])
}

/**
 * 菜单 / 路由状态
 *
 * 路由仍是静态注册的，这里只负责按当前用户角色/权限过滤菜单树；
 * 真正的路由拦截在 src/permission.ts 里做。
 */
export const usePermissionStore = defineStore('permission', {
  state: (): PermissionState => ({
    routers: [],
    addRouters: [],
    menuTabRouters: [],
    menuRootPath: ''
  }),
  getters: {
    getRouters(): AppRouteRecordRaw[] {
      return this.routers
    },
    getAddRouters(): AppRouteRecordRaw[] {
      return this.addRouters
    },
    getMenuTabRouters(): AppRouteRecordRaw[] {
      return this.menuTabRouters
    },
    getMenuRootPath(): string {
      return this.menuRootPath
    }
  },
  actions: {
    generateRoutes(): void {
      const userStore = useUserStoreWithOut()
      this.routers = filterRoutes(
        cloneDeep(remainingRouter) as AppRouteRecordRaw[],
        userStore.roles,
        userStore.permissions
      )
      this.addRouters = []
    },
    setMenuTabRouters(routers: AppRouteRecordRaw[]): void {
      this.menuTabRouters = routers
    },
    setMenuRootPath(path: string): void {
      this.menuRootPath = path
    }
  },
  persist: false
})

export const usePermissionStoreWithOut = () => {
  return usePermissionStore(store)
}
