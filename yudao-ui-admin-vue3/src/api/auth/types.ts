export interface LoginReq {
  username: string
  password: string
}

export interface LoginVO {
  accessToken: string
  expiresIn: number
}

export interface AuthUserVO {
  id: number
  username: string
  nickname: string
  avatar: string
  deptId: number
  role: string
}

export interface UserInfoVO {
  user: AuthUserVO
  roles: string[]
  permissions: string[]
}
