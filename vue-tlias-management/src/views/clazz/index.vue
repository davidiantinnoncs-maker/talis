<script setup>
import { ref,onMounted,watch } from 'vue' 
import { queryPageApi,addApi,queryByIdApi,updateApi,deleteByIdApi} from "@/api/clazz.js";
import { ElMessage, ElMessageBox } from 'element-plus'
import {getAllEmpsApi}from "@/api/emp.js";
const formLabelWidth = ref('80px')
const getMasterNameById = (id) => {
  if (!id) return '';
  const master = masters.value.find(item => item.id === id);
  return master ? master.name : '';
}
//搜索表单
const searchClazz = ref({
  name : '',
  date : [],
  begin:'',
  end:''
})
const clazzList = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const background = ref(true)
const total = ref(0)//分页条总记录数
const dialogVisible = ref(false)
const formTitle = ref('')
const clazzForm = ref()
const clazz = ref({
  name : '',
  room : '',
  beginDate : '',
  endDate : '',
  masterId : null,  // 改为 masterId
  subject : ''
})
//清空
const clear = () => {
  searchClazz.value = {
    name: '',
    date: [],
    begin: '',
    end: ''
  }
}
// 修复分页事件处理函数，添加参数接收
const handleSizeChange = (val) => {
  pageSize.value = val
  currentPage.value = 1  // 重置到第一页
  search()
}

const handleCurrentChange = (val) => {
  currentPage.value = val
  search()
}
//查询员工列表数据
const search = async() =>{
  const result = await queryPageApi(
    searchClazz.value.name,
    searchClazz.value.begin,
    searchClazz.value.end,
    currentPage.value,
    pageSize.value
  )
  if(result.code == 1){
    clazzList.value = result.data.rows
    total.value = result.data.total
  }
  
}
//侦听员工部门列表数据
watch(()=>searchClazz.value.date,(newValue,oldValue)=>{
  if (newValue.length == 2) {
    searchClazz.value.begin = newValue[0]
    searchClazz.value.end = newValue[1]
  } else {
    searchClazz.value.begin = ''
    searchClazz.value.end = ''
  }
})

onMounted(() => {
  queryAllEmps()//查询班主任列表数据
  search()//查询班级列表数据
  
})

//新增班级
const addClazz = () =>{
  dialogVisible.value = true
  formTitle.value = '新增班级'
  clazz.value = {
    name : '',
    room : '',
    beginDate : '',
    endDate : '',
    masterId : null,
    subject : ''
  }
  //当表单校验规则存在时，重置表单
  if (clazzForm.value) 
  clazzForm.value.resetFields()
}

//查询员工数据
const queryAllEmps = async() => {
  try {
    const result = await getAllEmpsApi()
    console.log('完整API返回:', result)
    if(result.code == 1){
      // 根据实际返回结构调整，可能是 result.data.rows
      masters.value = result.data.rows || result.data || []
      console.log('masters更新后:', masters.value)
    }
  } catch (error) {
    console.error('获取班主任数据时出错:', error)
  }
}
//学科列表数据
const subjects = ref([
  {name: 'java',value: 1},
  {name: '前端',value: 2},
  {name: '大数据',value: 3},
  {name: 'python',value: 4},
  {name: 'go',value: 5},
  {name: '嵌入式',value: 6}
])

//班主任列表数据
const masters = ref([])

//表单验证规则
const rules = ref({
  name: [
    { required: true, message: '请输入班级名称', trigger: 'blur' }
  ],
  beginDate: [
    { required: true, message: '请选择开课时间', trigger: 'change' }
  ],
  endDate: [
    { required: true, message: '请选择结课时间', trigger: 'change' }
  ],
  subject: [
    { required: true, message: '请选择学科', trigger: 'change' }
  ]
})
// 新增/修改员工
const save = async () => {
  if(!clazzForm.value){
    return
  }
  // 通过表单实例调用 validate 方法进行校验
  clazzForm.value.validate(async (valid) => {
    let result;
    if (valid) {
      //如果返回值有id则是修改
      if(clazz.value.id){
        result = await updateApi(clazz.value)
      }else{ 
        //如果没有则是新增
       result = await addApi(clazz.value)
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
    }})}

//修改班级
const update = async(id) =>{
  formTitle.value = '修改班级'
  if (clazzForm.value) 
  clazzForm.value.resetFields()
  const result = await queryByIdApi(id)
  if(result.code == 1){
    dialogVisible.value = true
    //数据回显-把查询出来的数据赋给dept
    clazz.value = result.data
  }
}

//删除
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
</script>

<template>
  <h1>班级管理</h1>
    <!-- 查询表单 -->
  <div class="container">
    <el-form :inline="true" :model="searchClazz" class="demo-form-inline">
    <el-form-item label="班级姓名">
      <el-input v-model="searchClazz.name" placeholder="请输入班级姓名" clearable />
    </el-form-item>
    <el-form-item label="班级开课时间">
      <el-date-picker
        v-model="searchClazz.date"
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
  <!-- 新增按钮 -->
  <div class="container">
      <el-button type="success" @click="addClazz">+新增班级</el-button>
  </div>
  <!-- 表格 -->
    <div class="container">
    <el-table :data="clazzList" border style="width: 100%">
      <el-table-column type="index" label="序号" width="80" align="center" />
      <el-table-column prop="name" label="班级姓名" width="200" align="center"/>
      <el-table-column prop="room" label="班级教室" width="100" align="center" />
      <el-table-column label="班主任" width="100" align="center">
  <template #default="scope">
    {{ getMasterNameById(scope.row.masterId) }}
  </template>
</el-table-column>
      <el-table-column prop="beginDate" label="开课时间" width="180" align="center" />
      <el-table-column prop="endDate" label="结课时间" width="180" align="center" />
      <el-table-column prop="status" label="状态" width="100" align="center" />
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button type="primary" size="mini" @click="update(scope.row.id)">
            <el-icon><Edit /></el-icon>编辑</el-button
          >
          <el-button type="danger" size="mini" @click="deleteById(scope.row.id)"
            ><el-icon><Delete /></el-icon>删除</el-button
          >
        </template>
      </el-table-column>
    </el-table>
  </div>
  <!-- 分页条 -->
    <div class="demo-pagination-block">
    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :page-sizes="[5, 10, 20, 50]"
      :disabled="disabled"
      :background="background"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
  <!-- 新增班级对话框 -->
  <el-dialog v-model="dialogVisible" :title="formTitle" width="500">
    <el-form :model="clazz" :rules="rules" ref="clazzForm">
      <el-form-item label="班级名称" :label-width="formLabelWidth" prop="name">
        <el-input v-model="clazz.name"/>
      </el-form-item>
      <el-form-item label="班级教室" :label-width="formLabelWidth" prop="room">
        <el-input v-model="clazz.room"/>
      </el-form-item>
      <el-form-item label="开课时间" :label-width="formLabelWidth" prop="beginDate">
      <el-date-picker
        v-model="clazz.beginDate"
        type="date"
        placeholder="请选择日期"
        value-format="YYYY-MM-DD"    
        style="width: 100%;"  />
      </el-form-item>
      <el-form-item label="结课时间" :label-width="formLabelWidth" prop="endDate">
        <el-date-picker
        v-model="clazz.endDate"
        type="date"
        placeholder="请选择日期"
        value-format="YYYY-MM-DD"   
        style="width: 100%;"   />
      </el-form-item>
      <el-form-item label="班主任" :label-width="formLabelWidth">
  <el-select v-model="clazz.masterId" placeholder="请选择班主任" style="width: 100%;">
    <el-option v-for="master in masters" :key="master.id" :label="master.name" :value="master.id"></el-option>
  </el-select>
</el-form-item>
      <el-form-item label="学科" :label-width="formLabelWidth" prop="subject">
  <el-select v-model="clazz.subject" placeholder="请选择学科" style="width: 100%;">
    <el-option v-for="subject in subjects" :key="subject.value" :label="subject.name" :value="subject.value"></el-option>
  </el-select>
</el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="showDialog = false">取消</el-button>
        <el-button type="primary" @click="save">
          确定
        </el-button>
      </div>
    </template>
  </el-dialog>
  </template>

<style scoped>
.container {
  margin: 10px 0;
}
.demo-pagination-block + .demo-pagination-block {
  margin-top: 10px;
}
.demo-pagination-block .demonstration {
  margin-bottom: 16px;
}
</style>