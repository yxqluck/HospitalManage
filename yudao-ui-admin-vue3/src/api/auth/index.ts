import request from '@/config/axios'
import type { LoginReq, LoginVO, UserInfoVO } from './types'

/** 登录 */
export const login = (data: LoginReq): Promise<LoginVO> =>
  request.post<LoginVO>({ url: '/hospital/auth/login', data })

/** 获取当前登录用户、角色、权限 */
export const getInfo = (): Promise<UserInfoVO> =>
  request.get<UserInfoVO>({ url: '/hospital/auth/get-info' })

/** 退出登录 */
export const logout = (): Promise<void> =>
  request.post<void>({ url: '/hospital/auth/logout' })
