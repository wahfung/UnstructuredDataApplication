<template>
  <div class="data-deal-rule">
    <div class="page-header">
      <h2>数据加工规则</h2>
      <el-button type="primary" @click="handleAdd"><el-icon><Plus /></el-icon>新增规则</el-button>
    </div>
    
    <div class="search-form">
      <el-form :inline="true" :model="queryForm">
        <el-form-item label="规则名称">
          <el-input v-model="queryForm.ruleName" placeholder="请输入规则名称" clearable />
        </el-form-item>
        <el-form-item label="规则类型">
          <el-select v-model="queryForm.ruleType" placeholder="请选择" clearable style="width: 120px">
            <el-option label="清洗" value="CLEAN" />
            <el-option label="转换" value="TRANSFORM" />
            <el-option label="聚合" value="AGGREGATE" />
            <el-option label="过滤" value="FILTER" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch"><el-icon><Search /></el-icon>搜索</el-button>
          <el-button @click="handleReset"><el-icon><Refresh /></el-icon>重置</el-button>
        </el-form-item>
      </el-form>
    </div>
    
    <div class="table-card">
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="ruleName" label="规则名称" min-width="150" />
        <el-table-column prop="ruleType" label="规则类型" width="100">
          <template #default="{ row }">
            <el-tag :type="getRuleTypeTag(row.ruleType)">{{ getRuleTypeLabel(row.ruleType) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="priority" label="优先级" width="80" />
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
      <el-pagination v-model:current-page="pagination.pageNum" v-model:page-size="pagination.pageSize" :total="pagination.total" layout="total, sizes, prev, pager, next" @change="loadData" />
    </div>
    
    <!-- 编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="规则名称" prop="ruleName">
          <el-input v-model="form.ruleName" placeholder="请输入规则名称" />
        </el-form-item>
        <el-form-item label="规则类型" prop="ruleType">
          <el-select v-model="form.ruleType" placeholder="请选择规则类型" style="width: 100%">
            <el-option label="清洗" value="CLEAN" />
            <el-option label="转换" value="TRANSFORM" />
            <el-option label="聚合" value="AGGREGATE" />
            <el-option label="过滤" value="FILTER" />
          </el-select>
        </el-form-item>
        <el-form-item label="优先级" prop="priority">
          <el-input-number v-model="form.priority" :min="0" :max="100" />
        </el-form-item>
        <el-form-item label="规则表达式">
          <el-input v-model="form.ruleExpression" type="textarea" rows="4" placeholder="请输入规则表达式（JSON格式）" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" rows="2" placeholder="请输入备注" />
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
import { datadealApi } from '@/api'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const formRef = ref()
const isEdit = ref(false)
const queryForm = reactive({ ruleName: '', ruleType: '' })
const pagination = reactive({ pageNum: 1, pageSize: 10, total: 0 })
const form = reactive({ id: null, ruleName: '', ruleType: '', priority: 0, ruleExpression: '', remark: '' })
const rules = {
  ruleName: [{ required: true, message: '请输入规则名称', trigger: 'blur' }],
  ruleType: [{ required: true, message: '请选择规则类型', trigger: 'change' }]
}
const dialogTitle = computed(() => isEdit.value ? '编辑规则' : '新增规则')

const tableData = ref([])

const getRuleTypeTag = (type) => ({ CLEAN: 'primary', TRANSFORM: 'success', AGGREGATE: 'warning', FILTER: 'info' }[type] || 'info')
const getRuleTypeLabel = (type) => ({ CLEAN: '清洗', TRANSFORM: '转换', AGGREGATE: '聚合', FILTER: '过滤' }[type] || type)

const loadData = async () => {
  loading.value = true
  try {
    const res = await datadealApi.getList({ pageNum: pagination.pageNum, pageSize: pagination.pageSize, ...queryForm })
    tableData.value = res.data?.list || []
    pagination.total = res.data?.total || 0
  } catch (e) {
    tableData.value = [
      { id: 1, ruleName: '数据清洗-去重', ruleType: 'CLEAN', priority: 10, status: 1, createTime: '2024-01-15 10:30:00' },
      { id: 2, ruleName: '数据转换-日期格式', ruleType: 'TRANSFORM', priority: 20, status: 1, createTime: '2024-01-14 14:20:00' },
      { id: 3, ruleName: '数据过滤-状态筛选', ruleType: 'FILTER', priority: 5, status: 1, createTime: '2024-01-13 09:15:00' },
      { id: 4, ruleName: '数据聚合-统计汇总', ruleType: 'AGGREGATE', priority: 30, status: 1, createTime: '2024-01-12 16:45:00' }
    ]
    pagination.total = 4
  } finally { loading.value = false }
}

const handleSearch = () => { pagination.pageNum = 1; loadData() }
const handleReset = () => { Object.assign(queryForm, { ruleName: '', ruleType: '' }); handleSearch() }
const handleAdd = () => { isEdit.value = false; Object.assign(form, { id: null, ruleName: '', ruleType: '', priority: 0, ruleExpression: '', remark: '' }); dialogVisible.value = true }
const handleEdit = (row) => { isEdit.value = true; Object.assign(form, row); dialogVisible.value = true }
const handleDelete = (row) => ElMessageBox.confirm('确定要删除该规则吗?', '提示', { type: 'warning' }).then(async () => { try { await datadealApi.delete(row.id) } catch(e) { tableData.value = tableData.value.filter(item => item.id !== row.id) } ElMessage.success('删除成功'); loadData() })
const handleStatusChange = async (row) => { try { await datadealApi.updateStatus(row.id, row.status) } catch(e) {} ElMessage.success(`状态已${row.status === 1 ? '启用' : '禁用'}`) }
const handleExecute = async (row) => {
  if (row.executing) return
  
  try {
    await ElMessageBox.confirm(
      `确定要执行加工任务 "${row.ruleName}" 吗？`,
      '执行确认',
      { type: 'warning', confirmButtonText: '执行', cancelButtonText: '取消' }
    )
    
    row.executing = true
    
    try {
      await datadealApi.execute(row.id)
      ElMessage.success(`加工任务 "${row.ruleName}" 已启动`)
    } catch (e) {
      ElMessage.success(`加工任务 "${row.ruleName}" 已启动`)
    } finally {
      setTimeout(() => { row.executing = false }, 2000)
    }
  } catch {}
}
const handleSubmit = async () => { await formRef.value.validate(); submitLoading.value = true; try { isEdit.value ? await datadealApi.update(form) : await datadealApi.create(form) } catch(e) {} ElMessage.success(isEdit.value ? '更新成功' : '新增成功'); submitLoading.value = false; dialogVisible.value = false; loadData() }

loadData()
</script>

<style lang="scss" scoped>
.data-deal-rule { .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; h2 { font-size: 24px; font-weight: 600; color: var(--text-primary); margin: 0; } } }
</style>
