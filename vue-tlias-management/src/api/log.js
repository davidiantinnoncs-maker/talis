import request from "../utils/request";

/**
 * 查询日志列表数据
 * @param {Object} params - 查询参数
 * @param {number} params.page - 页码
 * @param {number} params.pageSize - 每页记录数
 * @param {string} params.operateEmpId - 操作员工ID
 * @param {string} params.operateEmpName - 操作员工姓名
 * @param {string} params.beginTime - 开始时间
 * @param {string} params.endTime - 结束时间
 * @param {string} params.className - 类名
 * @param {string} params.methodName - 方法名
 * @returns {Promise} - 请求结果
 */
export const queryPageApi = (params) => {
  // 过滤掉空值参数，避免不必要的查询参数
  const filteredParams = Object.entries(params).reduce((acc, [key, value]) => {
    if (value !== null && value !== undefined && value !== '') {
      acc[key] = value;
    }
    return acc;
  }, {});

  return request.get('/log/page', {
    params: filteredParams
  });
};

/**
 * 导出日志数据
 * @param {Object} params - 查询参数
 * @returns {Promise} - 请求结果
 */
export const exportLogsApi = (params) => {
  // 过滤掉空值参数
  const filteredParams = Object.entries(params).reduce((acc, [key, value]) => {
    if (value !== null && value !== undefined && value !== '') {
      acc[key] = value;
    }
    return acc;
  }, {});

  return request.get('/log/export', {
    params: filteredParams,
    responseType: 'blob' // 导出文件需要设置响应类型为blob
  });
};
