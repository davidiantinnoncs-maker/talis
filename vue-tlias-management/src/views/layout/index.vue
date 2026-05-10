<script setup>
import { onMounted, ref } from 'vue';
import { ElMessage,ElMessageBox  } from 'element-plus';
import { useRouter } from 'vue-router';
// 无需额外导入，因为我们只是使用了 Element Plus 和 Vue Router 的基本功能

const currentUser = ref('')
const router = useRouter()

onMounted(() => {
  // 获取登录用户名
  const loginUser =JSON.parse(localStorage.getItem('loginUser'))
  if(loginUser && loginUser.name) {
    currentUser.value = loginUser.name
  }
})

// 退出登录
const logout = () => {

  //弹出确认框
  ElMessageBox.confirm(
    '确定要退出吗','提示',
    {
      confirmButtonText: '确定',cancelButtonText: '取消',type: 'warning',
    }
  )
    .then(async() => {
          //提示信息
          ElMessage.success('已退出登录')
          localStorage.removeItem('loginUser')
          //跳转页面
          router.push('/login')
    })
    .catch(() => {
      ElMessage.info('已取消退出')
    })
}

// 修改密码
const change = () => {
  const loginUser = JSON.parse(localStorage.getItem('loginUser'))
  if (loginUser && loginUser.id) {
    router.push(`/changePassword/${loginUser.id}`)
  } else {
    ElMessage.warning('未能获取到用户信息，请重新登录')
  }
}
</script>

<template>
  <div class="common-layout">
    <el-container>
      <!-- Header 区域 -->
      <el-header class="header">
        <span class="title">智能学生管理辅助系统</span>
        <span class="right_tool">
          <a href="JavaScript:void(0);" @click.prevent="change">
            <el-icon><EditPen /></el-icon> 修改密码 &nbsp;&nbsp;&nbsp; |
            &nbsp;&nbsp;&nbsp;
          </a>
          <a href="JavaScript:void(0);" @click="logout">
            <el-icon><SwitchButton /></el-icon> 退出登录【{{currentUser}}】
          </a>
        </span>
      </el-header>

      <el-container>
        <!-- 左侧菜单 -->
        <el-aside width="200px" class="aside">
          <el-menu router>
            <!-- 首页菜单 -->

            <el-menu-item index="/index">
              <el-icon><Promotion /></el-icon> 首页
            </el-menu-item>

            <!-- 班级管理菜单 -->
            <el-sub-menu index="/manage">
              <template #title>
                <el-icon><Menu /></el-icon> 班级学员管理
              </template>
              <el-menu-item index="/clazz">
                <el-icon><HomeFilled /></el-icon>班级管理
              </el-menu-item>
              <el-menu-item index="/stu">
                <el-icon><UserFilled /></el-icon>学员管理
              </el-menu-item>
            </el-sub-menu>

            <!-- 系统信息管理 -->
            <el-sub-menu index="/system">
              <template #title>
                <el-icon><Tools /></el-icon>系统信息管理
              </template>
              <el-menu-item index="/dept">
                <el-icon><HelpFilled /></el-icon>部门管理
              </el-menu-item>
              <el-menu-item index="/emp">
                <el-icon><Avatar /></el-icon>员工管理
              </el-menu-item>
            </el-sub-menu>

            <!-- 数据统计管理 -->
            <el-sub-menu index="/report">
              <template #title>
                <el-icon><Histogram /></el-icon>数据统计管理
              </template>
              <el-menu-item index="/empReport">
                <el-icon><InfoFilled /></el-icon>员工信息统计
              </el-menu-item>
              <el-menu-item index="/stuReport">
                <el-icon><Share /></el-icon>学员信息统计
              </el-menu-item>
              <el-menu-item index="/log">
                <el-icon><Document /></el-icon>日志信息统计
              </el-menu-item>
            </el-sub-menu>
          </el-menu>
        </el-aside>

        <!-- 主展示区域 -->
        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<style scoped>
.header {
  background-image: linear-gradient(
    to right,
    #00547d,
    #007fa4,
    #00aaa0,
    #00d072,
    #a8eb12
  );
}

.title {
  color: white;
  font-size: 40px;
  font-family: 楷体;
  line-height: 60px;
  font-weight: bolder;
}

.right_tool {
  float: right;
  line-height: 60px;
}

a {
  color: white;
  text-decoration: none;
}

.aside {
  width: 220px;
  border-right: 1px solid #ccc;
  height: 730px;
}
</style>
