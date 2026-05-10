<script setup>
import { ref, onMounted } from 'vue'
import { queryPageApi } from "@/api/log.js";
import { ElMessage, ElMessageBox } from 'element-plus'

//日志列表数据
const logList = ref([])

//分页参数
const currentPage = ref(1) //页码
const pageSize = ref(10) //每页展示记录数
const total = ref(0) //总记录数

//加载状态
const loading = ref(false)

//详情对话框
const detailDialogVisible = ref(false)
const currentLog = ref(null)

//筛选条件
const searchParams = ref({
  operateEmpId: '',
  operateEmpName: '',
  dateRange: [],
  beginTime: '',
  endTime: '',
  className: '',
  methodName: ''
})

//在页面加载时查询日志列表
onMounted(() => {
  search()
})

//监听日期范围变化，自动更新开始和结束时间
const updateDateRange = (value) => {
  if (value && value.length === 2) {
    searchParams.value.beginTime = value[0]
    searchParams.value.endTime = value[1]
  } else {
    searchParams.value.beginTime = ''
    searchParams.value.endTime = ''
  }
}

//查询日志列表数据
const search = async () => {
  loading.value = true
  try {
    const result = await queryPageApi({
      page: currentPage.value,
      pageSize: pageSize.value,
      operateEmpId: searchParams.value.operateEmpId,
      operateEmpName: searchParams.value.operateEmpName,
      beginTime: searchParams.value.beginTime,
      endTime: searchParams.value.endTime,
      className: searchParams.value.className,
      methodName: searchParams.value.methodName
    })
    if (result.code == 1) {
      logList.value = result.data.rows
      total.value = result.data.total
    } else {
      ElMessage.error("获取日志列表失败")
    }
  } catch (error) {
    ElMessage.error("网络请求失败")
  } finally {
    loading.value = false
  }
}

//清空筛选条件
const clear = () => {
  searchParams.value = {
    operateEmpId: '',
    operateEmpName: '',
    dateRange: [],
    beginTime: '',
    endTime: '',
    className: '',
    methodName: ''
  }
  search()
}

//每页展示记录数变化
const handleSizeChange = (size) => {
  pageSize.value = size
  search()
}

//页码变化时触发
const handleCurrentChange = (page) => {
  currentPage.value = page
  search()
}

//查看日志详情
const viewDetail = (log) => {
  currentLog.value = log
  detailDialogVisible.value = true
}

//导出日志
const exportLogs = () => {
  // 这里可以实现日志导出功能
  ElMessage.info('导出功能开发中...')
}
</script>

<template>
  <div class="log-management">
    <div class="header">
      <h1>日志管理</h1>
      <el-button type="success" @click="exportLogs" :icon="'el-icon-download'">导出日志</el-button>
    </div>
    
    <!-- 筛选表单 -->
    <div class="container">
      <el-card shadow="hover">
        <el-form :inline="true" :model="searchParams" class="demo-form-inline">
          <el-form-item label="操作员工ID" class="form-item">
            <el-input v-model="searchParams.operateEmpId" placeholder="请输入操作员工ID" style="width: 180px;" />
          </el-form-item>
          <el-form-item label="操作员工姓名" class="form-item">
            <el-input v-model="searchParams.operateEmpName" placeholder="请输入操作员工姓名" style="width: 200px;" />
          </el-form-item>
          <el-form-item label="操作时间" class="form-item">
            <el-date-picker
              v-model="searchParams.dateRange"
              type="daterange"
              range-separator="到"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD HH:mm:ss"
              format="YYYY-MM-DD HH:mm:ss"
              @change="updateDateRange"
              style="width: 300px"
              popper-class="date-picker"
            />
          </el-form-item>
          <el-form-item label="类名" class="form-item">
            <el-input v-model="searchParams.className" placeholder="请输入类名" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="方法名" class="form-item">
            <el-input v-model="searchParams.methodName" placeholder="请输入方法名" style="width: 200px;" />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="search" :loading="loading">查询</el-button>
            <el-button type="info" @click="clear">清空</el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </div>
    
    <!-- 数据展示表格 -->
    <div class="container">
      <el-card shadow="hover">
        <el-table 
          :data="logList" 
          border 
          style="width: 100%"
          :loading="loading"
          stripe
          @row-click="viewDetail"
          row-style="cursor: pointer;"
        >
          <el-table-column prop="id" label="日志ID" width="80" align="center" />
          <el-table-column prop="operateEmpName" label="操作员工" width="120" align="center" />
          <el-table-column prop="operateTime" label="操作时间" width="200" align="center" />
          <el-table-column prop="className" label="类名" min-width="250" align="left" />
          <el-table-column prop="methodName" label="方法名" width="180" align="center" />
          <el-table-column prop="methodParams" label="方法参数" min-width="200" align="left">
            <template #default="scope">
              <el-tooltip :content="scope.row.methodParams" placement="top" effect="light">
                <span class="ellipsis">{{ scope.row.methodParams }}</span>
              </el-tooltip>
            </template>
          </el-table-column>
          <el-table-column prop="returnValue" label="返回值" min-width="200" align="left">
            <template #default="scope">
              <el-tooltip :content="scope.row.returnValue" placement="top" effect="light">
                <span class="ellipsis">{{ scope.row.returnValue }}</span>
              </el-tooltip>
            </template>
          </el-table-column>
          <el-table-column prop="costTime" label="耗时(ms)" width="120" align="center">
            <template #default="scope">
              <span :class="{ 'cost-high': scope.row.costTime > 1000, 'cost-medium': scope.row.costTime > 500 && scope.row.costTime <= 1000 }">
                {{ scope.row.costTime }}
              </span>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>
    
    <!-- 分页 -->
    <div class="container">
      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[5, 10, 20, 30, 50]"
          background
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          class="pagination"
        />
      </div>
    </div>
    
    <!-- 日志详情对话框 -->
    <el-dialog
      v-model="detailDialogVisible"
      title="日志详情"
      width="80%"
      top="10vh"
    >
      <div class="detail-content" v-if="currentLog">
        <div class="detail-row">
          <span class="detail-label">日志ID：</span>
          <span class="detail-value">{{ currentLog.id }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">操作员工：</span>
          <span class="detail-value">{{ currentLog.operateEmpName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">操作时间：</span>
          <span class="detail-value">{{ currentLog.operateTime }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">类名：</span>
          <span class="detail-value">{{ currentLog.className }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">方法名：</span>
          <span class="detail-value">{{ currentLog.methodName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">方法参数：</span>
          <pre class="detail-pre">{{ currentLog.methodParams }}</pre>
        </div>
        <div class="detail-row">
          <span class="detail-label">返回值：</span>
          <pre class="detail-pre">{{ currentLog.returnValue }}</pre>
        </div>
        <div class="detail-row">
          <span class="detail-label">耗时：</span>
          <span class="detail-value">{{ currentLog.costTime }} ms</span>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<style scoped>
.log-management {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.header h1 {
  margin: 0;
  color: #303133;
  font-size: 24px;
  font-weight: 600;
}

.container {
  margin: 15px 0;
}

.ellipsis {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  width: 100%;
  display: inline-block;
}

.pagination-wrapper {
  display: flex;
  justify-content: flex-end;
  margin-top: 15px;
}

.detail-content {
  max-height: 500px;
  overflow-y: auto;
}

.detail-row {
  margin-bottom: 15px;
  display: flex;
  align-items: flex-start;
}

.detail-label {
  font-weight: 600;
  color: #606266;
  width: 100px;
  flex-shrink: 0;
  padding-right: 15px;
  text-align: right;
}

.detail-value {
  flex: 1;
  color: #303133;
  word-break: break-all;
}

.detail-pre {
  flex: 1;
  margin: 0;
  padding: 10px;
  background-color: #f5f7fa;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  overflow-x: auto;
  font-family: monospace;
  font-size: 13px;
  color: #303133;
}

.cost-high {
  color: #f56c6c;
  font-weight: 600;
}

.cost-medium {
  color: #e6a23c;
  font-weight: 500;
}

/* 响应式布局 */
@media (max-width: 1200px) {
  .log-management {
    padding: 10px;
  }
  
  .header h1 {
    font-size: 20px;
  }
  
  .detail-row {
    flex-direction: column;
  }
  
  .detail-label {
    text-align: left;
    margin-bottom: 5px;
  }
}

@media (max-width: 768px) {
  .header {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }
  
  .demo-form-inline {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .form-item {
    width: 100%;
  }
  
  .pagination-wrapper {
    justify-content: center;
  }
}
</style>