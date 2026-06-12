/**
 * 统一响应结构封装
 */
export class ApiResponse {
  constructor({ code, message, data, timestamp }) {
    this.code = code
    this.message = message
    this.data = data
    this.timestamp = timestamp
  }

  isSuccess() {
    return this.code === 200
  }
}

/**
 * 分页响应结构封装
 */
export class PageResponse extends ApiResponse {
  constructor({ code, message, data, timestamp, pageNum, pageSize, total, pages }) {
    super({ code, message, data, timestamp })
    this.pageNum = pageNum
    this.pageSize = pageSize
    this.total = total
    this.pages = pages
  }
}

/**
 * 解析后端统一返回
 */
export function parseResponse(responseData) {
  const { pageNum } = responseData
  if (pageNum !== undefined && pageNum !== null) {
    return new PageResponse(responseData)
  }
  return new ApiResponse(responseData)
}
