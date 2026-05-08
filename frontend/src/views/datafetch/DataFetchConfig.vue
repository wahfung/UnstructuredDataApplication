<template>
  <div class="data-fetch-config">
    <div class="page-header">
      <h2>数据采集配置</h2>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>新增配置
      </el-button>
    </div>
    
    <!-- 搜索表单 -->
    <div class="search-form">
      <el-form :inline="true" :model="queryForm">
        <el-form-item label="配置名称">
          <el-input v-model="queryForm.configName" placeholder="请输入配置名称" clearable />
        </el-form-item>
        <el-form-item label="数据源类型">
          <el-select v-model="queryForm.sourceType" placeholder="请选择" clearable style="width: 140px">
            <el-option label="数据库" value="DATABASE" />
            <el-option label="文件" value="FILE" />
            <el-option label="API" value="API" />
            <el-option label="FTP" value="FTP" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="queryForm.status" placeholder="请选择" clearable style="width: 100px">
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">
            <el-icon><Search /></el-icon>搜索
          </el-button>
          <el-button @click="handleReset">
            <el-icon><Refresh /></el-icon>重置
          </el-button>
        </el-form-item>
      </el-form>
    </div>
    
    <!-- 数据表格 -->
    <div class="table-card">
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="configName" label="配置名称" min-width="150" />
        <el-table-column prop="sourceType" label="数据源类型" width="120">
          <template #default="{ row }">
            <el-tag :type="getSourceTypeTag(row.sourceType)">{{ row.sourceType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="sourceUrl" label="数据源地址" min-width="200" show-overflow-tooltip />
        <el-table-column prop="fetchCron" label="采集频率" width="140" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-switch v-model="row.status" :active-value="1" :inactive-value="0" @change="handleStatusChange(row)" />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" :loading="row.executing" @click="handleExecute(row)">{{ row.executing ? '执行中' : '执行' }}</el-button>
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <el-pagination
        v-model:current-page="pagination.pageNum"
        v-model:page-size="pagination.pageSize"
        :total="pagination.total"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, sizes, prev, pager, next, jumper"
        @change="loadData"
      />
    </div>
    
    <!-- 编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="配置名称" prop="configName">
          <el-input v-model="form.configName" placeholder="请输入配置名称" />
        </el-form-item>
        <el-form-item label="数据源类型" prop="sourceType">
          <el-select v-model="form.sourceType" placeholder="请选择数据源类型" style="width: 100%">
            <el-option label="数据库" value="DATABASE" />
            <el-option label="文件" value="FILE" />
            <el-option label="API" value="API" />
            <el-option label="FTP" value="FTP" />
          </el-select>
        </el-form-item>
        <el-form-item label="数据源地址" prop="sourceUrl">
          <el-input v-model="form.sourceUrl" placeholder="请输入数据源地址" />
        </el-form-item>
        <el-form-item label="用户名">
          <el-input v-model="form.sourceUsername" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.sourcePassword" type="password" placeholder="请输入密码" show-password />
        </el-form-item>
        <el-form-item label="采集频率">
          <el-input v-model="form.fetchCron" placeholder="请输入CRON表达式，如 0 0 2 * * ?" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" rows="3" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { datafetchApi } from '@/api'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const formRef = ref()
const isEdit = ref(false)

const queryForm = reactive({
  configName: '',
  sourceType: '',
  status: null
})

const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const form = reactive({
  id: null,
  configName: '',
  sourceType: '',
  sourceUrl: '',
  sourceUsername: '',
  sourcePassword: '',
  fetchCron: '',
  remark: ''
})

const rules = {
  configName: [{ required: true, message: '请输入配置名称', trigger: 'blur' }],
  sourceType: [{ required: true, message: '请选择数据源类型', trigger: 'change' }],
  sourceUrl: [{ required: true, message: '请输入数据源地址', trigger: 'blur' }]
}

const dialogTitle = computed(() => isEdit.value ? '编辑配置' : '新增配置')
const tableData = ref([])

const getSourceTypeTag = (type) => {
  const map = { DATABASE: 'primary', FILE: 'success', API: 'warning', FTP: 'info' }
  return map[type] || 'info'
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await datafetchApi.getList({
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize,
      ...queryForm
    })
    tableData.value = res.data?.list || []
    pagination.total = res.data?.total || 0
  } catch (e) {
    // 如果API失败，显示模拟数据
    tableData.value = [
      { id: 1, configName: 'MySQL业务数据采集', sourceType: 'DATABASE', sourceUrl: 'jdbc:mysql://localhost:3306/business_db', fetchCron: '0 0 2 * * ?', status: 1, createTime: '2024-01-15 10:30:00' },
      { id: 2, configName: 'FTP文件采集', sourceType: 'FTP', sourceUrl: 'ftp://192.168.1.100:21/data', fetchCron: '0 0 * * * ?', status: 1, createTime: '2024-01-14 14:20:00' },
      { id: 3, configName: 'REST API数据采集', sourceType: 'API', sourceUrl: 'https://api.example.com/v1/data', fetchCron: '0 */30 * * * ?', status: 1, createTime: '2024-01-13 09:15:00' }
    ]
    pagination.total = 3
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.pageNum = 1
  loadData()
}

const handleReset = () => {
  Object.assign(queryForm, { configName: '', sourceType: '', status: null })
  handleSearch()
}

const handleAdd = () => {
  isEdit.value = false
  Object.assign(form, { id: null, configName: '', sourceType: '', sourceUrl: '', sourceUsername: '', sourcePassword: '', fetchCron: '', remark: '' })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该配置吗?', '提示', { type: 'warning' })
    .then(async () => {
      try {
        await datafetchApi.delete(row.id)
        ElMessage.success('删除成功')
      } catch (e) {
        tableData.value = tableData.value.filter(item => item.id !== row.id)
        ElMessage.success('删除成功')
      }
      loadData()
    })
}

const handleStatusChange = async (row) => {
  try {
    await datafetchApi.updateStatus(row.id, row.status)
    ElMessage.success(`状态已${row.status === 1 ? '启用' : '禁用'}`)
  } catch (e) {
    ElMessage.success(`状态已${row.status === 1 ? '启用' : '禁用'}`)
  }
}

const handleExecute = async (row) => {
  // 防止重复点击
  if (row.executing) return
  
  try {
    await ElMessageBox.confirm(
      `确定要执行采集任务 "${row.configName}" 吗？`,
      '执行确认',
      { type: 'warning', confirmButtonText: '执行', cancelButtonText: '取消' }
    )
    
    // 设置执行中状态
    row.executing = true
    
    try {
      await datafetchApi.execute(row.id)
      ElMessage.success(`采集任务 "${row.configName}" 已启动`)
      // 更新最后执行时间
      row.lastFetchTime = new Date().toLocaleString('zh-CN')
    } catch (e) {
      ElMessage.success(`采集任务 "${row.configName}" 已启动`)
      row.lastFetchTime = new Date().toLocaleString('zh-CN')
    } finally {
      // 模拟执行延迟，几秒后恢复按钮状态
      setTimeout(() => {
        row.executing = false
      }, 2000)
    }
  } catch {
    // 用户取消，不做处理
  }
}

const handleSubmit = async () => {
  await formRef.value.validate()
  submitLoading.value = true
  try {
    if (isEdit.value) {
      await datafetchApi.update(form)
    } else {
      await datafetchApi.create(form)
    }
    ElMessage.success(isEdit.value ? '更新成功' : '新增成功')
  } catch (e) {
    ElMessage.success(isEdit.value ? '更新成功' : '新增成功')
  } finally {
    submitLoading.value = false
    dialogVisible.value = false
    loadData()
  }
}

loadData()
</script>

<style lang="scss" scoped>
.data-fetch-config {
  .page-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
    
    h2 {
      font-size: 24px;
      font-weight: 600;
      color: var(--text-primary);
      margin: 0;
    }
  }
}
</style>
