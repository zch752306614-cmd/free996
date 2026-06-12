import service from './index'

/**
 * GET 请求
 */
export function get(url, params, config = {}) {
  return service.get(url, { params, ...config })
}

/**
 * POST 请求
 */
export function post(url, data, config = {}) {
  return service.post(url, data, config)
}

/**
 * PUT 请求
 */
export function put(url, data, config = {}) {
  return service.put(url, data, config)
}

/**
 * DELETE 请求
 */
export function del(url, params, config = {}) {
  return service.delete(url, { params, ...config })
}

export { default as request } from './index'
export * from './response'
