<script setup>
import { reactive, ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter, useRoute } from 'vue-router'
import { updatePasswordApi } from '@/api/emp.js'


onMounted(() => {
  console.log('Route params:', route.params)
  console.log('Employee ID:', route.params.id)
})

const router = useRouter()
const route = useRoute()
const passwordFormRef = ref()


const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const rules = {
  oldPassword: [
    { required: true, message: '请输入原密码', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少6位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    { 
      validator: (rule, value, callback) => {
        if (value !== passwordForm.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

const submitForm = async () => {
  if (!passwordFormRef.value) return
  
  await passwordFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        // 获取员工ID并调用API
        const empId = route.params.id
        await updatePasswordApi(
          empId,
          passwordForm.oldPassword,
          passwordForm.newPassword
        )
        ElMessage.success('密码修改成功')
        //重定向到登录页面
        router.push('/login')
      } catch (error) {
        // 处理原密码错误的情况
        if (error.response && error.response.data && error.response.data.code !== undefined) {
          if (error.response.data.code) { // 假设后端返回code=1表示原密码错误
            ElMessage.error('原密码错误')
          } else {
            ElMessage.error(error.response.data.msg || '密码修改失败')
          }
        } else {
          ElMessage.error(error.message || '密码修改失败')
        }
      }
    }
  })
}

const resetForm = () => {
  passwordFormRef.value.resetFields()
}
</script>

<template>
  <div class="change-password-container">
    <el-card class="password-card">
      <template #header>
        <div class="card-header">
          <span>修改密码</span>
        </div>
      </template>
      
      <el-form 
        :model="passwordForm" 
        :rules="rules" 
        ref="passwordFormRef"
        label-width="100px"
      >
        <el-form-item label="原密码" prop="oldPassword">
          <el-input 
            v-model="passwordForm.oldPassword" 
            type="password" 
            show-password
          />
        </el-form-item>
        
        <el-form-item label="新密码" prop="newPassword">
          <el-input 
            v-model="passwordForm.newPassword" 
            type="password" 
            show-password
          />
        </el-form-item>
        
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input 
            v-model="passwordForm.confirmPassword" 
            type="password" 
            show-password
          />
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="submitForm">确认修改</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.change-password-container {
  display: flex;
  justify-content: center;
  padding: 50px 0;
}

.password-card {
  width: 500px;
}

.card-header {
  font-size: 18px;
  font-weight: bold;
}
</style>