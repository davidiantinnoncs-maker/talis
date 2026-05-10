import request from "../utils/request";
//查询班级列表数据
export const queryPageApi = (name,begin,end,page,pageSize) => 
  request.get(`/clazzs?name=${name}&begin=${begin}&end=${end}&page=${page}&pageSize=${pageSize}`);


//用于给学员所属班级条件查询
export const getAllClazzsApi = () => 
  request.get('/clazzs?page=1&pageSize=1000');
//新增班级
export const addApi = (clazz) => request.post("/clazzs",clazz);

//根据id查询
export const queryByIdApi = (id) => request.get(`/clazzs/${id}`);
//修改
export const updateApi = (clazz) => request.put("/clazzs",clazz);

//删除
export const deleteByIdApi = (id) => request.delete(`/clazzs/${id}`)