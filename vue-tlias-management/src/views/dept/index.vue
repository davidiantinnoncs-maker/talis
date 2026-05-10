<script setup>
import { onMounted, ref } from "vue";
import { queryAllApi,addApi,queryByIdApi,updateApi,deleteByIdApi } from "@/api/dept";
import { ElMessage, ElMessageBox} from 'element-plus';

//查询部门数据
const search = async () => {
  /* const result = await axios.get(
    "https://m1.apifoxmock.com/m1/7034548-6754404-default/depts"
  );
  if (result.data.code == 1) {
    deptList.value = result.data.data;
  } */
  const result = await queryAllApi();
  if (result.code == 1) {
    deptList.value = result.data;
  }
};
onMounted(() => {
  search();
});
const deptList = ref([]);
// 新增部门对话框的状态
const dialogVisible = ref(false)
const dept = ref({name : ''})
const formTitle = ref('')
const deptFormRef = ref()
//保存部门
const save =  async () =>{
  /* 表单校验 */
  if(!deptFormRef.value){
    return
  }
  deptFormRef.value.validate(async(valid)=>{//valid是否校验通过：true/false
    if(valid){//通过
      let result;
      if(dept.value.id){//修改
        result = await updateApi(dept.value)
      }else{//新增
        result = await addApi(dept.value)
      }
      if(result.code == 1){
       ElMessage.success("新增部门成功")
      dialogVisible.value = false
      search()
      }else{
      ElMessage.error(result.msg)
      }
      }else{//不通过
      ElMessage.error("表单校验不通过")
    }
  })
  
}
//表单校验规则
const rules = ref({
  name: [
    { required: true, message: '部门名称必填', trigger: 'blur' },
    { min: 2, max: 10, message: '部门名称长度应为2到10位之间', trigger: 'blur' },
  ]
})
//新增部门
const addDept = () =>{
  dialogVisible.value = true
  formTitle.value = '新增部门'
  dept.value = {name : ''}
  //当表单校验规则存在时，重置表单
  if (deptFormRef.value) 
  deptFormRef.value.resetFields()
}

//修改部门
const update = async(id) =>{
  formTitle.value = '修改部门'
  if (deptFormRef.value) 
  deptFormRef.value.resetFields()
  const result = await queryByIdApi(id)
  if(result.code == 1){
    dialogVisible.value = true
    //数据回显-把查询出来的数据赋给dept
    dept.value = result.data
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
  <h1>部门管理</h1>
  <div class="container">
    <el-button type="primary" @click = "addDept">+ 新建部门</el-button>
  </div>
  <div class="container">
    <el-table :data="deptList" border style="width: 100%">
      <el-table-column type="index" label="序号" width="150" align="center" />
      <el-table-column
        prop="name"
        label="部门姓名"
        width="200"
        align="center"
      />
      <el-table-column prop="updateTime" label="最后操作时间" align="center" />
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
  <!-- 新增部门对话框 -->
  <el-dialog v-model="dialogVisible" :title="formTitle" width="500">
    <el-form :model="dept" :rules="rules" ref="deptFormRef">
      <el-form-item label="部门名称" :label-width="formLabelWidth" prop="name">
        <el-input v-model="dept.name"/>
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
  margin-top: 10px;
}
</style>
