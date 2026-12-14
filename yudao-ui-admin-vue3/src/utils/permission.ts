import { useUserStoreWithOut } from '@/store/modules/user'

/**
 * 字符权限校验
 * @param {Array} value 校验值
 * @returns {Boolean}
 */
export function checkPermi(permission: string[]) {
  const permissions = useUserStoreWithOut().permissions
  return permissions.has('*:*:*') || permission.some((item) => permissions.has(item))
}

/**
 * 角色权限校验
 * @param {string[]} value 校验值
 * @returns {Boolean}
 */
export function checkRole(value: string[]) {
  if (value && value instanceof Array && value.length > 0) {
    const permissionRoles = value
    const super_admin = 'super_admin'
    const roles = useUserStoreWithOut().roles || []
    const hasRole = roles.some((role: string) => {
      return super_admin === role || permissionRoles.includes(role)
    })
    return !!hasRole
  } else {
    // 翻译在报错时再取：模块顶层获取可能早于 setupI18n，只能拿到原样返回 key 的函数（与 hasPermi / hasRole 指令一致）
    const { t } = useI18n()
    console.error(t('permission.hasRole'))
    return false
  }
}
