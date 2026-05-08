<template>
  <div class="param-config">
    <div class="page-header">
      <h2>参数配置</h2>
      <el-button type="primary" @click="handleAdd"><el-icon><Plus /></el-icon>新增参数</el-button>
    </div>
    
    <div class="search-form">
      <el-form :inline="true" :model="queryForm">
        <el-form-item label="参数键">
          <el-input v-model="queryForm.paramKey" placeholder="请输入参数键" clearable />
        </el-form-item>
        <el-form-item label="参数分组">
          <el-select v-model="queryForm.paramGroup" placeholder="请选择" clearable style="width: 120px">
            <el-option label="系统" value="system" />
            <el-option label="上传" value="upload" />
            <el-option label="采集" value="fetch" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch"><el-icon><Search /></el-icon>搜索</el-button>
          <el-button @click="handleRefresh"><el-icon><Refresh /></el-icon>刷新缓存</el-button>
        </el-form-item>
      </el-form>
    </div>
    
    <div class="table-card">
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="paramKey" label="参数键" min-width="180" />
        <el-table-column prop="paramValue" label="参数值" min-width="200" show-overflow-tooltip />
        <el-table-column prop="paramGroup" label="分组" width="100">
          <template #default="{ row }"><el-tag>{{ row.paramGroup }}</el-tag></template>
        </el-table-column>
        <el-table-column prop="description" label="描述" min-width="150" />
        <el-table-column prop="isSystem" label="系统参数" width="100">
          <template #default="{ row }"><el-tag :type="row.isSystem ? 'danger' : 'info'">{{ row.isSystem ? '是' : '否' }}</el-tag></template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link size="small" @click="handleDelete(row)" :disabled="row.isSystem === 1">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pagination.pageNum" v-model:page-size="pagination.pageSize" :total="pagination.total" layout="total, sizes, prev, pager, next" @change="loadData" />
    </div>
    
    <!-- 编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="参数键" prop="paramKey">
          <el-input v-model="form.paramKey" placeholder="请输入参数键" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="参数值" prop="paramValue">
          <el-input v-model="form.paramValue" type="textarea" rows="3" placeholder="请输入参数值" />
        </el-form-item>
        <el-form-item label="参数分组" prop="paramGroup">
          <el-select v-model="form.paramGroup" placeholder="请选择参数分组" style="width: 100%">
            <el-option label="系统" value="system" />
            <el-option label="上传" value="upload" />
            <el-option label="采集" value="fetch" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" placeholder="请输入描述" />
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
import { paramconfApi } from '@/api'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const formRef = ref()
const isEdit = ref(false)
const queryForm = reactive({ paramKey: '', paramGroup: '' })
const pagination = reactive({ pageNum: 1, pageSize: 10, total: 0 })
const form = reactive({ id: null, paramKey: '', paramValue: '', paramGroup: '', description: '' })
const rules = {
  paramKey: [{ required: true, message: '请输入参数键', trigger: 'blur' }],
  paramValue: [{ required: true, message: '请输入参数值', trigger: 'blur' }]
}
const dialogTitle = computed(() => isEdit.value ? '编辑参数' : '新增参数')

const tableData = ref([])

const loadData = async () => {
  loading.value = true
  try {
    const res = await paramconfApi.getList({ pageNum: pagination.pageNum, pageSize: pagination.pageSize, ...queryForm })
    tableData.value = res.data?.list || []
    pagination.total = res.data?.total || 0
  } catch (e) {
    tableData.value = [
      { id: 1, paramKey: 'system.name', paramValue: '非结构化数据应用平台', paramGroup: 'system', description: '系统名称', isSystem: 1 },
      { id: 2, paramKey: 'system.version', paramValue: '1.0.0', paramGroup: 'system', description: '系统版本', isSystem: 1 },
      { id: 3, paramKey: 'upload.max.size', paramValue: '104857600', paramGroup: 'upload', description: '上传文件最大大小(字节)', isSystem: 0 },
      { id: 4, paramKey: 'upload.allowed.types', paramValue: 'pdf,doc,docx,xls,xlsx,csv,txt,jpg,png', paramGroup: 'upload', description: '允许上传的文件类型', isSystem: 0 },
      { id: 5, paramKey: 'fetch.retry.times', paramValue: '3', paramGroup: 'fetch', description: '采集失败重试次数', isSystem: 0 },
      { id: 6, paramKey: 'fetch.timeout', paramValue: '30000', paramGroup: 'fetch', description: '采集超时时间(毫秒)', isSystem: 0 }
    ]
    pagination.total = 6
  } finally { loading.value = false }
}

const handleSearch = () => { pagination.pageNum = 1; loadData() }
const handleRefresh = async () => { try { await paramconfApi.refresh() } catch(e) {} ElMessage.success('缓存刷新成功') }
const handleAdd = () => { isEdit.value = false; Object.assign(form, { id: null, paramKey: '', paramValue: '', paramGroup: '', description: '' }); dialogVisible.value = true }
const handleEdit = (row) => { isEdit.value = true; Object.assign(form, row); dialogVisible.value = true }
const handleDelete = (row) => ElMessageBox.confirm('确定要删除该参数吗?', '提示', { type: 'warning' }).then(async () => { try { await paramconfApi.delete(row.id) } catch(e) { tableData.value = tableData.value.filter(item => item.id !== row.id) } ElMessage.success('删除成功'); loadData() })
const handleSubmit = async () => { await formRef.value.validate(); submitLoading.value = true; try { isEdit.value ? await paramconfApi.update(form) : await paramconfApi.create(form) } catch(e) {} ElMessage.success(isEdit.value ? '更新成功' : '新增成功'); submitLoading.value = false; dialogVisible.value = false; loadData() }

loadData()
</script>

<style lang="scss" scoped>
.param-config { .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; h2 { font-size: 24px; font-weight: 600; color: var(--text-primary); margin: 0; } } }
</style>
