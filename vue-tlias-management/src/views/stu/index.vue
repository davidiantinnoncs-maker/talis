<script setup>
import { ref, onMounted} from 'vue'
import { queryPageApi,deleteByIdApi,addApi,updateApi,queryByIdApi,updateViolationApi } from '@/api/stu'
import { getAllClazzsApi } from '@/api/clazz'
import { ElMessage,ElMessageBox } from 'element-plus'
//条件查询
const searchStu = ref({
  name: '',
  degree: '',
  clazzId: ''                                 
})
//新增/修改表单
const stu = ref({
  name: '',
  no: '',
  gender: '',
  phone: '',
  idCard: '',
  isCollege: '',
  address: '',
  degree: '',
  graduationDate: '',
  clazzId: '',
  score: ''
})

const stuList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const background = ref(true)
const total = ref(0)
const clazzList = ref([]) // 班级数据
const dialogVisible = ref(false)
const dialogTitle = ref('新增员工')
const stuForm = ref(null)
const dialogVisible2 = ref(false)
const dialogTitle2 = ref('提示')
// 在现有ref声明区域添加新的响应式变量
const currentViolationId = ref(null)
const violationForm = ref({
  score: 1
})
const violationFormRef = ref(null)

const search = async () => {
  try {
    const result = await queryPageApi(
      searchStu.value.name,
      searchStu.value.degree,
      searchStu.value.clazzId,
      currentPage.value || 1,     // 确保有默认值
      pageSize.value || 10 
    )
    if(result.code == 1){
      stuList.value = result.data.rows
      total.value = result.data.total
    }
  } catch (error) {
    console.error('查询学员失败:', error)
  }
}
const clear = () => { 
  searchStu.value.name = ''
  searchStu.value.degree = ''
  searchStu.value.clazzId = ''
  search()
}

const handleSizeChange = () => {
  search()
}

const handleCurrentChange = () => {
  search()
}

//获取班级数据
const queryAllClazzs = async () => {
  try {
    const result = await getAllClazzsApi()
    console.log('班级API返回结果:', result) // 调试用
    if(result.code == 1){
      clazzList.value = result.data.rows || result.data // 兼容两种数据结构
    }
  } catch (error) {
    console.error('查询班级失败:', error)
  }
}

onMounted(()=>{ 
  search()
  queryAllClazzs() // 获取班级数据
})

//新增学员
const addStu = () => { 
  dialogVisible.value = true
  dialogTitle.value = '新增学员'
  //清空列表数据
  stu.value = {}
    //当表单校验规则存在时，重置表单
    if (stuForm.value) 
    stuForm.value.resetFields()
}
//编辑
const edit = async (id) => { 
  const result = await queryByIdApi(id)
  if (result.code == 1) {
    stu.value = result.data
    dialogVisible.value = true
    dialogTitle.value = '修改员工'
  } else {
    ElMessage.error(result.msg)
  }
}
// 保存学员信息（新增或修改）
const save = async () => {
  if (!stuForm.value) return
  
  await stuForm.value.validate(async (valid) => {
    let result;
    if (valid) {
      try {
         //如果返回值有id则是修改
      if(stu.value.id){
        result = await updateApi(stu.value)
      }else{ 
        //如果没有则是新增
       result = await addApi(stu.value)
      }
        if (result.code == 1) {
          ElMessage.success('保存成功')
          dialogVisible.value = false
          search() // 重新查询数据
        } else {
          ElMessage.error(result.msg)
        }
      } catch (error) {
        ElMessage.error('保存失败')
        console.error('保存学员失败:', error)
      }
    }
  })
}
// 表单验证规则
const rules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 10, message: '姓名长度为2-10个字符', trigger: 'blur' }
  ],
  no: [
    { required: true, message: '请输入学号', trigger: 'blur' },
    { max: 20, message: '学号长度不能超过20个字符', trigger: 'blur' } // 根据数据库字段长度调整
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' }
  ],
  idCard: [
    { required: true, message: '请输入身份证号', trigger: 'blur' }
  ],
  isCollege: [
    { required: true, message: '请选择', trigger: 'change' }
  ],
  clazzId: [
    { required: true, message: '请选择班级', trigger: 'change' }
  ],
  // 可以根据需要添加更多字段的验证规则
}
//根据id删除学员
//单行删除
const deleteById = async(id) =>{
  //弹出确认框
  ElMessageBox.confirm(
    '确定要删除吗','提示',
    {
      confirmButtonText: '确定',cancelButtonText: '取消',type: 'warning',
    }
  )
    .then(async() => {
      const result = await deleteByIdApi(id)
      if(result.code == 1){
        ElMessage({
          message: '删除成功',
          type: 'success',
        })
        search()
      }else{
        ElMessage.error(result.msg)      }
    })
    .catch(() => {
      ElMessage.info('已取消删除')
    })
}
//记录勾选需要删除的id
const selectIds = ref([])

//复选框勾选发生变化时触发
const handleSelectionChange = (selection) => {
  selectIds.value = selection.map(item => item.id)
}

// 在现有的rules对象下方添加
const violationRules = {
  score: [
    { required: true, message: '请输入扣分', trigger: 'blur' },
    { 
      validator: (rule, value, callback) => {
        const score = Number(value);
        if (isNaN(score)) {
          callback(new Error('请输入有效数字'));
        } else if (score < 1 || score > 100) {
          callback(new Error('扣分必须在1-100之间'));
        } else {
          callback();
        }
      },
      trigger: 'blur'
    }
  ]
}
//批量删除
const deleteByIds = () => { 
  //弹出确认框
  ElMessageBox.confirm(
    '确定要删除吗','提示',
    {
      confirmButtonText: '确定',cancelButtonText: '取消',type: 'warning',
    }
  )
    .then(async() => {
      if(selectIds.value.length == 0){
        ElMessage.warning('请选择要删除的员工')
        return
      }
      const result = await deleteByIdApi(selectIds.value)
      if(result.code == 1){
        ElMessage({
          message: '删除成功',
          type: 'success',
        })
        search()
      }else{
        ElMessage.error(result.msg)      }
    })
    .catch(() => {
      ElMessage.info('已取消删除')
    })
}

//违纪
// 修改现有的violation函数
const violation = (id) => {
  currentViolationId.value = id
  violationForm.value.score = 1  // 默认扣分为1
  dialogVisible2.value = true
  dialogTitle2.value = '违纪扣分'
}
// 添加新的保存违纪记录函数
// 更新保存违纪记录函数
const saveViolation = async () => {
  if (!currentViolationId.value) return
  
  // 表单验证
  if (violationFormRef.value) {
    const isValid = await violationFormRef.value.validate().catch(() => false)
    if (!isValid) {
      return // 验证失败，不继续执行
    }
  }
  
  try {
    const result = await updateViolationApi(currentViolationId.value, violationForm.value.score)
    if (result.code == 1) {
      ElMessage.success('违纪记录保存成功')
      dialogVisible2.value = false
      search() // 重新查询数据，更新表格中的违纪次数和扣分
    } else {
      ElMessage.error(result.msg)
    }
  } catch (error) {
    ElMessage.error('保存失败')
    console.error('保存违纪记录失败:', error)
  }
}

</script>

<template>
  <h1>学员管理</h1>
  <div class="container">
    <el-form :inline="true" :model="searchStu" class="demo-form-inline">
    <el-form-item label="姓名">
      <el-input v-model="searchStu.name" placeholder="请输入姓名"/>
    </el-form-item>
    <el-form-item label="最高学历">
      <el-select v-model="searchStu.degree" placeholder="请选择" clearable>
        <el-option label="初中" value="1" />
        <el-option label="高中" value="2" />
        <el-option label="专科" value="3" />
        <el-option label="本科" value="4" />
        <el-option label="硕士" value="5" />
        <el-option label="博士" value="6" />
      </el-select>
    </el-form-item>
    <el-form-item label="所属班级">
      <el-select v-model="searchStu.clazzId" placeholder="请选择" clearable>
        <el-option label="请选择" value=""></el-option>
        <el-option v-for="clazz in clazzList" :key="clazz.id" :label="clazz.name" :value="clazz.id" />
      </el-select>
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="search">查询</el-button>
      <el-button type="info" @click="clear">清空</el-button>
    </el-form-item>
  </el-form>
  </div>

      <!-- 功能按钮 -->
  <div class="container">
    <el-button type="primary" @click="addStu">+ 新增学员</el-button>
    <el-button type="danger" @click="deleteByIds">- 批量删除</el-button>
  </div>

  <!-- 数据展示表格 -->
  <div class="container">
    <el-table :data="stuList" border style="width: 100%" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="50" align="center" />
    <el-table-column prop="name" label="姓名" width="100" align="center" />
    <el-table-column prop="no" label="学号" width="110" align="center" />
    <el-table-column prop="clazzName" label="班级" width="120" align="center" />
    <el-table-column prop="gender" label="性别" width="60" align="center">
      <template #default="scope">
        <el-tag v-if="scope.row.gender == 1">男</el-tag>
        <el-tag v-else>女</el-tag>
      </template>
    </el-table-column>
    <el-table-column label="手机号" width="110" align="center">
      <template #default="scope">
        <el-tag v-if="scope.row.phone">{{ scope.row.phone }}</el-tag>
        <el-tag v-else>无</el-tag>
      </template>
    </el-table-column>
    <el-table-column label="最高学历" width="85" align="center">
      <template #default="scope">
        <span v-if="scope.row.degree == 1">初中</span>
        <span v-else-if="scope.row.degree == 2">高中</span>
        <span v-else-if="scope.row.degree == 3">大专</span>
        <span v-else-if="scope.row.degree == 4">本科</span>
        <span v-else-if="scope.row.degree == 5">硕士</span>
        <span v-else-if="scope.row.degree == 6">博士</span>
        <span v-else>其他</span>
      </template> 
    </el-table-column>
    <el-table-column prop="violationCount" label="违纪次数" width="85" align="center"/>
    <el-table-column prop="violationScore" label="违纪扣分" width="85" align="center"/>
    <el-table-column prop="updateTime" label="最后操作时间" width="160" align="center"/>
    <el-table-column label="操作" align="center">
      <template #default="scope">
          <el-button type="primary" size="small" @click="edit(scope.row.id)">
            <el-icon><Edit /></el-icon>编辑</el-button>
          <el-button type="warning" size="small" @click="violation(scope.row.id)">
            <el-icon><Edit /></el-icon>违纪</el-button>
          <el-button type="danger" size="small" @click="deleteById(scope.row.id)"
            ><el-icon><Delete /></el-icon>删除</el-button>
        </template>
    </el-table-column>
  </el-table>
  </div>
    <!-- 分页 -->
  <div class="container">
    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :page-sizes="[5 , 10, 20, 30, 40 , 50 , 75 , 100]"
      :background="background"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
  <!-- 新增/修改员工的对话框 -->
  <el-dialog v-model="dialogVisible" :title="dialogTitle">
      <el-form :model="stu" :rules="rules" ref="stuForm" label-width="80px">
        <!-- 基本信息 -->
        <!-- 第一行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="姓名" prop="name" >
              <el-input v-model="stu.name" placeholder="请输入学员姓名"></el-input>
            </el-form-item>
          </el-col>
          
          <el-col :span="12">
            <el-form-item label="学号" prop="no">
              <el-input v-model="stu.no" placeholder="请输入学员学号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第二行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
      <el-select v-model="stu.gender" placeholder="请选择性别" style="width: 100%;">
        <el-option label="男" value="1"></el-option>
        <el-option label="女" value="2"></el-option>
      </el-select>
    </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="stu.phone" placeholder="请输入员工手机号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第三行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="身份证号" prop="idCard">
              <el-input v-model="stu.idCard" placeholder="请输入员工身份证号"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否院校" prop="isCollege">
              <el-select v-model="stu.isCollege" placeholder="请选择" style="width: 100%;">
              <el-option label="是" value="1"></el-option>
              <el-option label="否" value="2"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第四行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="联系地址" prop="address">
              <el-input v-model="stu.address" placeholder="请输入联系地址"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="最高学历" prop="degree">
              <el-select v-model="stu.degree" style="width: 100%;" placeholder="请选择">
                <el-option label="初中" value="1"></el-option>
                <el-option label="高中" value="2"></el-option>
                <el-option label="大专" value="3"></el-option>
                <el-option label="本科" value="4"></el-option>
                <el-option label="硕士" value="5"></el-option>
                <el-option label="博士" value="6"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第五行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="毕业时间" prop="graduationDate">
              <el-date-picker v-model="stu.graduationDate" type="date" style="width: 100%;" placeholder="选择日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
          </el-col>
        
          <el-col :span="12">
            <el-form-item label="所属班级" prop="clazzId">
              <el-select v-model="stu.clazzId" placeholder="请选择部门" style="width: 100%;">
                <el-option v-for="clazz in clazzList" :key="clazz.id" :label="clazz.name" :value="clazz.id"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <!-- 底部按钮 -->
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="save">保存</el-button>
        </span>
      </template>
  </el-dialog>
 <!-- 修改违纪信息对话框 -->
<el-dialog v-model="dialogVisible2" :title="dialogTitle2">
  <el-form :model="violationForm" :rules="violationRules" ref="violationFormRef" label-width="80px">
    <el-form-item label="扣分" prop="score">
      <el-input 
        v-model="violationForm.score" 
        placeholder="请输入扣分(1-100)"
        type="number"
        min="1"
        max="100">
      </el-input>
    </el-form-item>
  </el-form>
  <template #footer>
    <span class="dialog-footer">
      <el-button @click="dialogVisible2 = false">取消</el-button>
      <el-button type="primary" @click="saveViolation">保存</el-button>
    </span>
  </template>
</el-dialog>
</template>

<style scoped>
.container {
  padding-top: 10px;
}
</style>