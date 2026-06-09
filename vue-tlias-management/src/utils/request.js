import axios from "axios";
import { ElMessage } from "element-plus";
import router from "../router";
//创建axios实例对象
const request = axios.create({
  baseURL: "/api",
  timeout: 600000,
});

//axios请求request拦截器 - 获取localstorage中的token，并设置给请求头
request.interceptors.request.use(
  (config) => {
    //从本地存储localStorage中获取token
    const loginUser =JSON.parse(localStorage.getItem("loginUser"));
    //判断token是否存在
    if (loginUser && loginUser.token) {
      //设置请求头，增加令牌信息
      config.headers.token = loginUser.token;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

//axios响应拦截器
request.interceptors.response.use(
  (response) => {//成功
    return response.data;
  },
  (error) => {//失败
    if(error.response && error.response.status === 401){
      //提示信息
      ElMessage.error("登录超时，请重新登录！");
      //跳转到登录页面
      router.push("/login");
    }
    return Promise.reject(error);
  }
);
export default request;
