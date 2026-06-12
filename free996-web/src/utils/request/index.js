import axios from 'axios'
import { API_BASE_URL, REQUEST_TIMEOUT, ResultCode, TOKEN_KEY } from '@/constants'
import { parseResponse } from './response'

/** 401 跳转锁，防止并发请求重复跳转 */
let isRedirecting = false

/**
 * 创建 Axios 实例
 */
const service = axios.create({
  baseURL: API_BASE_URL,
  timeout: REQUEST_TIMEOUT,
  headers: {
    'Content-Type': 'application/json;charset=UTF-8'
  }
})

/**
 * 请求拦截器 - Token 注入
 */
service.interceptors.request.use(
  config => {
    const token = localStorage.getItem(TOKEN_KEY)
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => Promise.reject(error)
)

/**
 * 响应拦截器 - 统一错误处理
 */
service.interceptors.response.use(
  response => {
    const result = parseResponse(response.data)

    if (result.isSuccess()) {
      return result
    }

    return Promise.reject(new Error(result.message || '请求失败'))
  },
  error => {
    const status = error.response?.status
    const message = error.response?.data?.message || error.message || '网络异常'

    if (status === ResultCode.UNAUTHORIZED) {
      handleUnauthorized()
    }

    return Promise.reject(new Error(message))
  }
)

function handleUnauthorized() {
  if (isRedirecting) return
  isRedirecting = true
  localStorage.removeItem(TOKEN_KEY)
  window.location.href = '/login'
}

export default service
