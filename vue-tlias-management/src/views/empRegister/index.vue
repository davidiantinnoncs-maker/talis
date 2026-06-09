<script setup>
  import { ref } from 'vue'
  import { ElMessage } from 'element-plus'
  import { useRouter } from 'vue-router'
  import { empRegisterApi } from '@/api/empRegister'

  let registerForm = ref({ username: '', password: '', confirmPassword: '', name: '' })
  const router = useRouter()

  const register = async () => {
    // 表单校验
    if (!registerForm.value.username || !registerForm.value.password) {
      ElMessage.error('用户名和密码不能为空')
      return
    }
    if (registerForm.value.password !== registerForm.value.confirmPassword) {
      ElMessage.error('两次输入的密码不一致')
      return
    }
    if (registerForm.value.password.length < 6) {
      ElMessage.error('密码长度不能少于6位')
      return
    }

    // 调用注册接口
    try {
      const result = await empRegisterApi({
        username: registerForm.value.username,
        password: registerForm.value.password,
        name: registerForm.value.name
      })
      if (result.code) {
        ElMessage.success('注册成功，即将跳转到登录页')
        setTimeout(() => {
          router.push('/login')
        }, 1500)
      } else {
        ElMessage.error(result.msg || '注册失败')
      }
    } catch (error) {
      ElMessage.error('注册失败，请稍后重试')
    }
  }

  const clear = () => {
    registerForm.value.username = ''
    registerForm.value.password = ''
    registerForm.value.confirmPassword = ''
    registerForm.value.name = ''
  }
</script>

<template>
  <div id="container">
    <div class="register-form">
      <el-form label-width="80px">
        <p class="title">员工注册</p>
        <el-form-item label="用户名" prop="username">
          <el-input v-model="registerForm.username" placeholder="请输入用户名"></el-input>
        </el-form-item>

        <el-form-item label="姓名" prop="name">
          <el-input v-model="registerForm.name" placeholder="请输入姓名（选填）"></el-input>
        </el-form-item>

        <el-form-item label="密码" prop="password">
          <el-input type="password" v-model="registerForm.password" placeholder="请输入密码（至少6位）"></el-input>
        </el-form-item>

        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input type="password" v-model="registerForm.confirmPassword" placeholder="请再次输入密码"></el-input>
        </el-form-item>

        <el-form-item>
          <el-button class="button" type="primary" @click="register">注 册</el-button>
          <el-button class="button" type="info" @click="clear">重 置</el-button>
        </el-form-item>

        <div class="login-link">
          <el-link type="primary" @click="router.push('/login')">已有账号？返回登录</el-link>
        </div>

      </el-form>
    </div>
  </div>
</template>

<style scoped>
#container {
  padding: 10%;
  min-height: 100vh;
  background-image: url('../../assets/bg1.jpg');
  background-repeat: no-repeat;
  background-size: cover;
}

.register-form {
  max-width: 400px;
  padding: 30px;
  margin: 0 auto;
  border: 1px solid #e0e0e0;
  border-radius: 10px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.5);
  background-color: white;
}

.title {
  font-size: 30px;
  font-family: '楷体';
  text-align: center;
  margin-bottom: 30px;
  font-weight: bold;
}

.button {
  margin-top: 30px;
  width: 120px;
}

.login-link {
  text-align: center;
  margin-bottom: 10px;
}
</style>