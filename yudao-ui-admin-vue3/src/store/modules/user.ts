import { store } from '@/store'
import { defineStore } from 'pinia'
import { getAccessToken, removeToken, setToken } from '@/utils/auth'
import { resetRouter } from '@/router'
import { usePermissionStoreWithOut } from './permission'
// 与 tagsView 互相引用：双方只在 action 运行时取对方 store，模块加载阶段不访问，循环引用安全
import { useTagsViewStoreWithOut } from './tagsView'
import * as AuthApi from '@/api/auth'
import { CACHE_KEY, deleteUserCache, useCache } from '@/hooks/web/useCache'

interface UserVO {
  id: number
  avatar: string
  nickname: string
  deptId: number
}

interface UserInfoVO {
  permissions: Set<string>
  roles: string[]
  isSetUser: boolean
  user: UserVO
}

const emptyUser = (): UserVO => ({
  id: 0,
  avatar: '',
  nickname: '',
  deptId: 0
})

/**
 * 用户状态
 *
 * 登录、用户信息都来自后端 /hospital/auth 接口：
 * - 登录成功只保存 accessToken；
 * - 刷新页面后根据 token 调 get-info 恢复用户、角色、权限。
 */
export const useUserStore = defineStore('admin-user', {
  state: (): UserInfoVO => ({
    permissions: new Set<string>(),
    roles: [],
    isSetUser: false,
    user: emptyUser()
  }),
  getters: {
    getPermissions(): Set<string> {
      return this.permissions
    },
    getRoles(): string[] {
      return this.roles
    },
    getIsSetUser(): boolean {
      return this.isSetUser
    },
    getUser(): UserVO {
      return this.user
    }
  },
  actions: {
    /** 登录：拿 token 后再拉取用户信息 */
    async login(username: string, password: string) {
      const data = await AuthApi.login({ username: username.trim(), password })
      setToken(data.accessToken)
      await this.getInfo()
    },
    /** 刷新页面或登录后恢复用户信息 */
    async getInfo() {
      if (!getAccessToken()) {
        this.resetState()
        return
      }
      const data = await AuthApi.getInfo()
      this.user = {
        id: data.user.id,
        avatar: data.user.avatar || '',
        nickname: data.user.nickname,
        deptId: data.user.deptId || 0
      }
      this.roles = data.roles || []
      this.permissions = new Set(data.permissions || [])
      this.isSetUser = true

      // hasRole / checkRole 等旧代码仍会从缓存读取角色，这里同步写一份，避免两套数据不一致
      const { wsCache } = useCache()
      wsCache.set(CACHE_KEY.USER, { user: this.user, roles: this.roles })
    },
    /** 退出登录 */
    async loginOut() {
      try {
        await AuthApi.logout()
      } catch {
        // token 过期时退出接口也可能失败，忽略即可
      }
      this.clearSession()
    },
    /** 清理本地会话 */
    clearSession() {
      removeToken()
      this.resetState()
      deleteUserCache()
      useTagsViewStoreWithOut().delAllViews()
      usePermissionStoreWithOut().$reset()
      resetRouter()
    },
    resetState() {
      this.permissions = new Set<string>()
      this.roles = []
      this.isSetUser = false
      this.user = emptyUser()
    }
  }
})

export const useUserStoreWithOut = () => {
  return useUserStore(store)
}
