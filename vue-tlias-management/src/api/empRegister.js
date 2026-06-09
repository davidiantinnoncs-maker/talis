import request from '../utils/request'

export const empRegisterApi = (data) => {
    return request.post('/emp/register', data)
}

export const getDeptListApi = () => {
    return request.get('/depts')
}