<script setup>
import { ref, watch,onMounted, } from 'vue'
import { queryPageApi,addApi,queryByIdApi,updateApi,deleteByIdApi } from "@/api/emp.js";
import { queryAllApi as queryAllDeptApi } from "@/api/dept.js";
import { ElMessage,ElMessageBox } from 'element-plus'

//token
const token = ref('')


//搜索表单
const searchEmp = ref({
  name : '',
  gender : '',
  date : [],
  begin:'',
  end:''
})
// 在 script setup 的顶部，和其他 ref 一起定义
const empForm = ref(null); // 用于获取表单实例
onMounted(()=>{
  search()//查询员工列表
  queryAllDepts()//查询部门列表数据
  getToken() //获取token
})

//获取token
const getToken = () =>{ 
  const loginUser = JSON.parse(localStorage.getItem('loginUser'))
  if(loginUser && loginUser.token) {
    token.value = loginUser.token
  }
}
//查询员工列表数据
const search = async() =>{
  const result = await queryPageApi(
    searchEmp.value.name,
    searchEmp.value.gender,
    searchEmp.value.begin,
    searchEmp.value.end,
    currentPage.value,
    pageSize.value
  )
  if(result.code == 1){
    empList.value = result.data.rows
    total.value = result.data.total
  }
  
}


//清空
const clear = () =>{ 
  searchEmp.value ={
  name : '',
  gender : '',
  date : [],
  begin:'',
  end:''
  }
  search()
}

//员工列表数据
const empList =ref([]) 

//侦听员工部门列表数据
watch(()=>searchEmp.value.date,(newValue,oldValue)=>{
  if (newValue.length == 2) {
    searchEmp.value.begin = newValue[0]
    searchEmp.value.end = newValue[1]
  } else {
    searchEmp.value.begin = ''
    searchEmp.value.end = ''
  }
})
//分页
const currentPage = ref(1)//页码
const pageSize = ref(10)//每页展示记录数
const background = ref(true)//背景色
const total = ref(0)//分页条总记录数

//每页展示记录数变化
const handleSizeChange = () => {
  search();
}
//页码变化时触发
const handleCurrentChange = () => {
  search()
}

//新增/修改表单
const employee = ref({
  username: '',
  name: '',
  gender: '',
  phone: '',
  job: '',
  salary: '',
  deptId: '',
  entryDate: '',
  image: '',
  exprList: []
})

// 控制弹窗
const dialogVisible = ref(false)
const dialogTitle = ref('新增员工')

//文件上传
// 图片上传成功后触发
const handleAvatarSuccess = (response) => {
  employee.value.image = response.data
}
// 文件上传之前触发
const beforeAvatarUpload = (rawFile) => {
  if (rawFile.type !== 'image/jpeg' && rawFile.type !== 'image/png') {
    ElMessage.error('只支持上传图片')
    return false
  } else if (rawFile.size / 1024 / 1024 > 10) {
    ElMessage.error('只能上传10M以内图片')
    return false
  }
  return true
}

const addEmp = () => { 
  dialogVisible.value = true
  dialogTitle.value = '新增员工'
  //清空列表数据
  employee.value = {}
  employee.value.exprList = []
  //当表单校验规则存在时，重置表单
    if (empForm.value) 
    empForm.value.resetFields()
}
//职位列表数据
const jobs = ref([
  {name: '班主任',value: 1},
  {name: '讲师',value: 2},
  {name: '教研主管',value: 3},
  {name: '学工主管',value: 4},
  {name: '咨询师',value: 5},
  {name: '其他',value: 6}
])

//性别列表数据
const genders = ref([
  {name: '男',value: 1},
  {name: '女',value: 2}
])

//部门列表数据
const depts = ref([])

//查询所有部门数据
const queryAllDepts = async() =>{
  const result = await queryAllDeptApi()
  if (result.code == 1) {
    depts.value = result.data 
  }
}

//添加工作经历
const addExprItem = () =>{
  employee.value.exprList.push({company:"",job:"",begin:"",end:"",exprDate:[]})
}

//删除工作经历
const deleteExprItem = (index) =>{
  employee.value.exprList.splice(index,1)//splice([从哪个开始删],[删几个])
}

//侦听员工工作经历
watch(()=>employee.value.exprList,(newValue,oldValue)=>{
  if (employee.value.exprList && employee.value.exprList.length > 0) {
    employee.value.exprList.forEach((expr)=>{
      expr.begin = expr.exprDate[0]
      expr.end = expr.exprDate[1]
    })
  } 
  }
),{deep:true}

// 新增/修改员工
const save = async () => {
  if(!empForm.value){
    return
  }
  // 通过表单实例调用 validate 方法进行校验
  empForm.value.validate(async (valid) => {
    let result;
    if (valid) {
      //如果返回值有id则是修改
      if(employee.value.id){
        result = await updateApi(employee.value)
      }else{ 
        //如果没有则是新增
       result = await addApi(employee.value)
      }
      
      // 校验通过，执行保存逻辑
      if (result.code == 1) {
        ElMessage.success("操作成功");
        dialogVisible.value = false;
        search();
      } else {
        ElMessage.error(result.msg);
      }
    } else {
      // 校验不通过，可以在这里添加提示信息（可选，Element Plus 会自动提示）
      console.log('表单校验失败');
      return false;
    }
    
  }
);
}

//表单校验规则
//用户名：必填，长度2-20字符
const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur'}
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },

    /**
     * 手机号正则表达式
     * /....../: 正则表达式的开头
     * ^: 匹配字符串的开头
     * 1[3-9]\d{9}: 匹配以1开头的13-19开头的11位数字
     * $: 匹配字符串的结尾
     * \d:任意数字
     * {9}:量词，出现几次
     */
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  
}

//编辑
const edit = async (id) => { 
  const result = await queryByIdApi(id)
  if (result.code == 1) { 
    dialogVisible.value = true
    dialogTitle.value = '修改员工'
    employee.value = result.data

    //解决工作经历的数据回显问题
    let exprList = employee.value.exprList
    if(exprList != null && exprList.length > 0){
      //遍历exprList
      exprList.forEach(expr => { 
        expr.exprDate = [expr.begin,expr.end]
      });
    }
  }
}

//根据id删除员工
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
</script>

<template>
  <h1>员工管理</h1>
  <!-- 查询表单 -->
  <div class="container">
    <el-form :inline="true" :model="searchEmp" class="demo-form-inline">
    <el-form-item label="姓名">
      <el-input v-model="searchEmp.name" placeholder="请输入姓名"/>
    </el-form-item>
    <el-form-item label="性别">
      <el-select
        v-model="searchEmp.gender"
        placeholder="请选择性别"
        clearable
      >
        <el-option label="男" value="1" />
        <el-option label="女" value="2" />
      </el-select>
    </el-form-item>
    <el-form-item label="入职时间">
      <el-date-picker
        v-model="searchEmp.date"
        type="daterange"
        range-separator="到"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
        value-format="YYYY-MM-DD"
        :size="size"
      />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="search">查询</el-button>
      <el-button type="info" @click="clear">清空</el-button>
    </el-form-item>
  </el-form>
  </div>
  <!-- 功能按钮 -->
  <div class="container">
    <el-button type="primary" @click="addEmp">+ 新增员工</el-button>
    <el-button type="danger" @click="deleteByIds">- 批量删除</el-button>
  </div>
  <!-- 数据展示表格 -->
  <div class="container">
    <el-table :data="empList" border style="width: 100%" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
    <el-table-column prop="name" label="姓名" width="120" align="center" />
    <el-table-column prop="gender" label="性别" width="120" align="center">
      <template #default="scope">
        <el-tag v-if="scope.row.gender == 1">男</el-tag>
        <el-tag v-else>女</el-tag>
      </template>
    </el-table-column>
    <el-table-column label="图像" width="120" align="center">
      <template #default="scope">
        <img :src="scope.row.image" height="40px">
      </template>
    </el-table-column>
    <el-table-column label="所属部门" width="120" align="center">
      <template #default="scope">
        <span v-if="scope.row.job == 1">班主任</span>
        <span v-else-if="scope.row.job == 2">讲师</span>
        <span v-else-if="scope.row.job == 3">教研主管</span>
        <span v-else-if="scope.row.job == 4">学工主管</span>
        <span v-else-if="scope.row.job == 5">咨询师</span>
        <span v-else>其他</span>
      </template> 
    </el-table-column>
    <el-table-column prop="job" label="职位" width="120" align="center"/>
    <el-table-column prop="entryDate" label="入职日期" width="180" align="center"/>
    <el-table-column prop="updateTime" label="最后操作时间" width="180" align="center"/>
    <el-table-column label="操作" align="center">
      <template #default="scope">
          <el-button type="primary" size="mini" @click="edit(scope.row.id)">
            <el-icon><Edit /></el-icon>编辑</el-button
          >
          <el-button type="danger" size="mini" @click="deleteById(scope.row.id)"
            ><el-icon><Delete /></el-icon>删除</el-button
          >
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
      <el-form :model="employee" :rules="rules" ref="empForm" label-width="80px">
        <!-- 基本信息 -->
        <!-- 第一行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="employee.username" placeholder="请输入员工用户名，2-20个字"></el-input>
            </el-form-item>
          </el-col>
          
          <el-col :span="12">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="employee.name" placeholder="请输入员工姓名，2-10个字"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第二行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
              <el-select v-model="employee.gender" placeholder="请选择性别" style="width: 100%;">
                <el-option v-for="gender in genders" :key="gender.value" :label="gender.name" :value="gender.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="employee.phone" placeholder="请输入员工手机号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第三行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="职位">
              <el-select v-model="employee.job" placeholder="请选择职位" style="width: 100%;">
                <el-option v-for="job in jobs" :key="job.value" :label="job.name" :value="job.value"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="薪资">
              <el-input v-model="employee.salary" placeholder="请输入员工薪资"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第四行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属部门">
              <el-select v-model="employee.deptId" placeholder="请选择部门" style="width: 100%;">
                <el-option v-for="dept in depts" :key="dept.id" :label="dept.name" :value="dept.id"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入职日期">
              <el-date-picker v-model="employee.entryDate" type="date" style="width: 100%;" placeholder="选择日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第五行 -->
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="头像">
              <el-upload
                class="avatar-uploader"
                action="/api/upload"
                :headers = "{'token':token}"
                :show-file-list="false"
                :on-success="handleAvatarSuccess"
                :before-upload="beforeAvatarUpload"
                >
                <img v-if="employee.image" :src="employee.image" class="avatar" />
                <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
              </el-upload>
            </el-form-item>
          </el-col>
        </el-row>
        

        <!-- 工作经历 -->
        <!-- 第六行 -->
        <el-row :gutter="10">
          <el-col :span="24">
            <el-form-item label="工作经历">
              <el-button type="success" size="small" @click="addExprItem">+ 添加工作经历</el-button>
            </el-form-item>
          </el-col>
        </el-row>
        
        <!-- 第七行 ...  工作经历 -->
        <el-row :gutter="3" v-for="expr in employee.exprList">
          <el-col :span="10">
            <el-form-item size="small" label="时间" label-width="80px">
              <el-date-picker v-model="expr.exprDate" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD" ></el-date-picker>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item size="small" label="公司" label-width="60px">
              <el-input placeholder="请输入公司名称" v-model="expr.company"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item size="small" label="职位" label-width="60px">
              <el-input placeholder="请输入职位" v-model="expr.job"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="2">
            <el-form-item size="small" label-width="0px">
              <el-button type="danger" @click="deleteExprItem">- 删除</el-button>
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
</template>

<style scoped>
.container {
  margin: 10px 0px;
}
.avatar {
  height: 40px;
}
.avatar-uploader .avatar {
  width: 78px;
  height: 78px;
  display: block;
}
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 78px;
  height: 78px;
  text-align: center;
  border-radius: 10px;
  /* 添加灰色的虚线边框 */
  border: 1px dashed var(--el-border-color);
}
</style>