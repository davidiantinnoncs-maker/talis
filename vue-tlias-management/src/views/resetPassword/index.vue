<script setup>
  import { ref } from 'vue'
  import { resetPasswordApi } from '@/api/emp'
  import { ElMessage } from 'element-plus'
  import { useRouter } from 'vue-router'

  let resetForm = ref({username:'', name:'', newPassword:'', confirmPassword:''})
  const router = useRouter()

  // 重置密码
  const resetPassword = async() => {
    if(!resetForm.value.username){
      ElMessage.error('请输入用户名')
      return
    }
    if(!resetForm.value.name){
      ElMessage.error('请输入注册时的姓名')
      return
    }
    if(!resetForm.value.newPassword){
      ElMessage.error('请输入新密码')
      return
    }
    if(resetForm.value.newPassword.length < 6){
      ElMessage.error('密码长度不能少于6位')
      return
    }
    if(resetForm.value.newPassword !== resetForm.value.confirmPassword){
      ElMessage.error('两次输入的密码不一致')
      return
    }

    const result = await resetPasswordApi(
      resetForm.value.username,
      resetForm.value.name,
      resetForm.value.newPassword
    )
    if(result.code){
      ElMessage.success('密码重置成功，请登录')
      router.push('/login')
    }else{
      ElMessage.error(result.msg)
    }
  }

  // 返回登录
  const goBack = () => {
    router.push('/login')
  }
</script>

<template>
  <div id="container">
    <div class="reset-form">
      <el-form label-width="80px">
        <p class="title">重置密码</p>

        <el-form-item label="用户名" prop="username">
          <el-input v-model="resetForm.username" placeholder="请输入用户名"></el-input>
        </el-form-item>

        <el-form-item label="姓名" prop="name">
          <el-input v-model="resetForm.name" placeholder="请输入注册时的姓名"></el-input>
        </el-form-item>

        <el-form-item label="新密码" prop="newPassword">
          <el-input type="password" v-model="resetForm.newPassword" placeholder="请输入新密码（至少6位）"></el-input>
        </el-form-item>

        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input type="password" v-model="resetForm.confirmPassword" placeholder="请再次输入新密码"></el-input>
        </el-form-item>

        <el-form-item>
          <el-button class="button" type="primary" @click="resetPassword">重置密码</el-button>
          <el-button class="button" type="info" @click="goBack">返回登录</el-button>
        </el-form-item>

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

.reset-form {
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
</style>