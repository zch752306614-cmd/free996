import { get } from '@/utils/request/request'

/**
 * 健康检查
 */
export function fetchHealth() {
  return get('/health')
}
