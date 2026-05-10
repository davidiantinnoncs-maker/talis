import request from "../utils/request";
//查询学员列表数据
export const queryPageApi = (name,degree,clazzId,page,pageSize) => 
  request.get(`/students?name=${name}&degree=${degree}&clazzId=${clazzId}&page=${page}&pageSize=${pageSize}`);

//新增学员
export const addApi = (student) => request.post("/students",student);

//根据id查询学员
export const queryByIdApi = (id) => request.get(`/students/${id}`);
//修改学员
export const updateApi = (student) => request.put("/students",student);

//删除学员
export const deleteByIdApi = (ids) => request.delete(`/students/${ids}`);

//修改违纪信息
export const updateViolationApi = (id,score) => request.put(`/students/violation/${id}/${score}`);

