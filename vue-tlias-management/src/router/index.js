import { createRouter, createWebHistory } from "vue-router";

import IndexView from "@/views/index/index.vue";
import ClazzView from "@/views/clazz/index.vue";
import StuView from "@/views/stu/index.vue";
import DeptView from "@/views/dept/index.vue";
import EmpView from "@/views/emp/index.vue";
import EmpReportView from "@/views/report/emp/index.vue";
import StuReportView from "@/views/report/stu/index.vue";
import LogView from "@/views/log/index.vue";
import LoginView from "@/views/login/index.vue";
import EmpRegisterView from "@/views/empRegister/index.vue";
import LayoutView from "@/views/layout/index.vue";

const routes = [
  {
    path: "/",
    name: "main",
    component: LayoutView,
    redirect: { name: "index" },
    children: [
      { path: "index", name: "index", component: IndexView },
      { path: "clazz", name: "clazz", component: ClazzView },
      { path: "stu", name: "stu  ", component: StuView },
      { path: "dept", name: "dept", component: DeptView },
      { path: "emp", name: "emp", component: EmpView },
      { path: "empReport", name: "empReport", component: EmpReportView },
      { path: "stuReport", name: "stuReport", component: StuReportView },
      { path: "log", name: "log", component: LogView },
      { path: "changePassword/:id", name: "changePassword", component: () => import("@/views/changePassword/index.vue") }
    ],
  },
  { path: "/login", name: "login", component: LoginView },
  { path: "/emp-register", name: "emp-register", component: EmpRegisterView },
  { path: "/reset-password", name: "reset-password", component: () => import("@/views/resetPassword/index.vue") },

];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

// 添加导航守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('loginUser');
  
  if (to.name !== 'login' && to.name !== 'emp-register' && to.name !== 'reset-password' && !token) {
    next({ name: 'login' });
  } else {
    next();
  }
});
export default router;
