import request from "../utils/request";

//查询员工列表数据
export const queryPageApi = (name,gender,begin,end,page,pageSize) => 
  request.get(`/emps?name=${name}&gender=${gender}&begin=${begin}&end=${end}&page=${page}&pageSize=${pageSize}`);

//用于给添加班级列表的员工数据
export const getAllEmpsApi = () => 
  request.get('/emps?page=1&pageSize=1000'); // 获取足够多的数据
//新增
export const addApi = (emp) => request.post("/emps",emp);


//根据id查询
export const queryByIdApi = (id) => request.get(`/emps/${id}`);
//修改
export const updateApi = (emp) => request.put("/emps",emp);

//删除
export const deleteByIdApi = (ids) => request.delete(`/emps?ids=${ids}`)

// 修改 updatePasswordApi 函数 - 不需要原密码
export const updatePasswordApi = (id, newPassword) => {
  const requestData = {
    newPassword: newPassword
  };
  return request.put(`/emps/changePassword/${id}`, requestData);
}

// 重置密码（登录前）
export const resetPasswordApi = (username, name, newPassword) => {
  const requestData = {
    username: username,
    name: name,
    newPassword: newPassword
  };
  return request.post('/reset-password', requestData);
}