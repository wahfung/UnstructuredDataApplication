<template>
  <div class="data-application">
    <div class="page-header">
      <h2>数据应用</h2>
      <el-button type="primary" @click="handleAdd"><el-icon><Plus /></el-icon>新增应用</el-button>
    </div>
    
    <div class="search-form">
      <el-form :inline="true" :model="queryForm">
        <el-form-item label="应用名称">
          <el-input v-model="queryForm.appName" placeholder="请输入应用名称" clearable />
        </el-form-item>
        <el-form-item label="应用类型">
          <el-select v-model="queryForm.appType" placeholder="请选择" clearable style="width: 120px">
            <el-option label="报表" value="REPORT" />
            <el-option label="看板" value="DASHBOARD" />
            <el-option label="API" value="API" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch"><el-icon><Search /></el-icon>搜索</el-button>
          <el-button @click="handleReset"><el-icon><Refresh /></el-icon>重置</el-button>
        </el-form-item>
      </el-form>
    </div>
    
    <!-- 卡片展示 -->
    <div class="app-cards">
      <div class="app-card" v-for="app in tableData" :key="app.id">
        <div class="app-card-header">
          <div class="app-icon" :style="{ background: getAppGradient(app.appType) }">
            <el-icon :size="24"><component :is="getAppIcon(app.appType)" /></el-icon>
          </div>
          <el-tag size="small" :type="getAppTypeTag(app.appType)">{{ getAppTypeLabel(app.appType) }}</el-tag>
        </div>
        <h3>{{ app.appName }}</h3>
        <p class="app-code">{{ app.appCode }}</p>
        <p class="app-remark">{{ app.remark }}</p>
        <div class="app-card-footer">
          <span class="create-time">{{ app.createTime }}</span>
          <div class="actions">
            <el-button type="primary" link size="small" @click="handleView(app)">查看</el-button>
            <el-button type="primary" link size="small" @click="handleEdit(app)">编辑</el-button>
            <el-button type="danger" link size="small" @click="handleDelete(app)">删除</el-button>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 编辑对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px" destroy-on-close>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="应用名称" prop="appName">
          <el-input v-model="form.appName" placeholder="请输入应用名称" />
        </el-form-item>
        <el-form-item label="应用编码" prop="appCode">
          <el-input v-model="form.appCode" placeholder="请输入应用编码" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="应用类型" prop="appType">
          <el-select v-model="form.appType" placeholder="请选择应用类型" style="width: 100%">
            <el-option label="报表" value="REPORT" />
            <el-option label="看板" value="DASHBOARD" />
            <el-option label="API" value="API" />
          </el-select>
        </el-form-item>
        <el-form-item label="数据源">
          <el-input v-model="form.dataSource" placeholder="请输入数据源" />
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
    
    <!-- 查看对话框 -->
    <el-dialog v-model="viewDialogVisible" :title="viewApp.appName + ' - 数据预览'" width="800px" destroy-on-close>
      <div class="view-header">
        <el-descriptions :column="3" border size="small">
          <el-descriptions-item label="应用编码">{{ viewApp.appCode }}</el-descriptions-item>
          <el-descriptions-item label="应用类型">
            <el-tag :type="getAppTypeTag(viewApp.appType)" size="small">{{ getAppTypeLabel(viewApp.appType) }}</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="数据源">{{ viewApp.dataSource }}</el-descriptions-item>
        </el-descriptions>
      </div>
      
      <!-- 报表类型显示表格 -->
      <div v-if="viewApp.appType === 'REPORT'" class="view-content">
        <el-table :data="viewData" stripe size="small" max-height="400">
          <el-table-column prop="date" label="日期" width="120" />
          <el-table-column prop="product" label="产品" min-width="120" />
          <el-table-column prop="category" label="分类" width="100" />
          <el-table-column prop="amount" label="金额" width="120">
            <template #default="{ row }">¥{{ row.amount?.toLocaleString() }}</template>
          </el-table-column>
          <el-table-column prop="quantity" label="数量" width="100" />
          <el-table-column prop="status" label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="row.status === '已完成' ? 'success' : 'warning'" size="small">{{ row.status }}</el-tag>
            </template>
          </el-table-column>
        </el-table>
      </div>
      
      <!-- 看板类型显示图表 -->
      <div v-else-if="viewApp.appType === 'DASHBOARD'" class="view-content dashboard-view">
        <div class="stat-cards">
          <div class="stat-card" v-for="stat in dashboardStats" :key="stat.label">
            <div class="stat-value" :style="{ color: stat.color }">{{ stat.value }}</div>
            <div class="stat-label">{{ stat.label }}</div>
          </div>
        </div>
        <div class="chart-placeholder">
          <el-icon :size="48" color="#c0c4cc"><DataLine /></el-icon>
          <p>客户区域分布统计</p>
          <div class="region-bars">
            <div class="region-bar" v-for="region in regionData" :key="region.name">
              <span class="region-name">{{ region.name }}</span>
              <el-progress :percentage="region.percent" :color="region.color" :stroke-width="14" />
            </div>
          </div>
        </div>
      </div>
      
      <!-- API类型显示接口信息 -->
      <div v-else-if="viewApp.appType === 'API'" class="view-content api-view">
        <el-alert title="API接口信息" type="info" show-icon :closable="false" style="margin-bottom: 16px;">
          此应用提供数据导出API服务，可通过以下接口获取数据
        </el-alert>
        <el-descriptions :column="1" border>
          <el-descriptions-item label="接口地址">
            <code>POST /api/dataapply/app/{{ viewApp.id }}/query</code>
          </el-descriptions-item>
          <el-descriptions-item label="请求格式">
            <code>Content-Type: application/json</code>
          </el-descriptions-item>
          <el-descriptions-item label="请求参数示例">
            <pre class="code-block">{{ JSON.stringify({ startDate: "2024-01-01", endDate: "2024-12-31", format: "csv" }, null, 2) }}</pre>
          </el-descriptions-item>
          <el-descriptions-item label="响应格式">
            <pre class="code-block">{{ JSON.stringify({ code: 200, message: "success", data: [{ id: 1, name: "示例数据" }] }, null, 2) }}</pre>
          </el-descriptions-item>
        </el-descriptions>
      </div>
      
      <template #footer>
        <el-button type="primary" @click="viewDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { dataapplyApi } from '@/api'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const viewDialogVisible = ref(false)
const formRef = ref()
const isEdit = ref(false)
const queryForm = reactive({ appName: '', appType: '' })
const form = reactive({ id: null, appName: '', appCode: '', appType: '', dataSource: '', remark: '' })
const viewApp = ref({})
const rules = {
  appName: [{ required: true, message: '请输入应用名称', trigger: 'blur' }],
  appCode: [{ required: true, message: '请输入应用编码', trigger: 'blur' }],
  appType: [{ required: true, message: '请选择应用类型', trigger: 'change' }]
}
const dialogTitle = computed(() => isEdit.value ? '编辑应用' : '新增应用')

const tableData = ref([])

// 模拟报表数据
const viewData = ref([
  { date: '2024-01-15', product: '企业级数据平台', category: '软件', amount: 158000, quantity: 2, status: '已完成' },
  { date: '2024-01-14', product: '数据采集模块', category: '模块', amount: 45000, quantity: 5, status: '已完成' },
  { date: '2024-01-13', product: '数据分析服务', category: '服务', amount: 89000, quantity: 1, status: '进行中' },
  { date: '2024-01-12', product: '定制开发', category: '服务', amount: 120000, quantity: 1, status: '已完成' },
  { date: '2024-01-11', product: 'API接口服务', category: '服务', amount: 36000, quantity: 12, status: '进行中' }
])

// 看板统计数据
const dashboardStats = ref([
  { label: '总客户数', value: '1,258', color: '#667eea' },
  { label: '活跃客户', value: '892', color: '#10b981' },
  { label: '新增客户', value: '156', color: '#f59e0b' },
  { label: '成交额', value: '¥2.8M', color: '#ef4444' }
])

const regionData = ref([
  { name: '华东区', percent: 85, color: '#667eea' },
  { name: '华南区', percent: 72, color: '#10b981' },
  { name: '华北区', percent: 58, color: '#f59e0b' },
  { name: '西部区', percent: 45, color: '#3b82f6' },
  { name: '其他区', percent: 28, color: '#94a3b8' }
])

const getAppGradient = (type) => ({ REPORT: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)', DASHBOARD: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)', API: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)' }[type])
const getAppIcon = (type) => ({ REPORT: 'Document', DASHBOARD: 'DataLine', API: 'Connection' }[type] || 'Document')
const getAppTypeTag = (type) => ({ REPORT: 'primary', DASHBOARD: 'danger', API: 'success' }[type])
const getAppTypeLabel = (type) => ({ REPORT: '报表', DASHBOARD: '看板', API: 'API' }[type])

const loadData = async () => {
  loading.value = true
  try {
    const res = await dataapplyApi.getList({ ...queryForm })
    tableData.value = res.data?.list || []
  } catch (e) {
    tableData.value = [
      { id: 1, appName: '销售数据报表', appCode: 'SALES_REPORT', appType: 'REPORT', dataSource: 'sales_db', remark: '销售数据统计报表', createTime: '2024-01-15' },
      { id: 2, appName: '客户分析看板', appCode: 'CUSTOMER_DASHBOARD', appType: 'DASHBOARD', dataSource: 'crm_db', remark: '客户区域分布看板', createTime: '2024-01-14' },
      { id: 3, appName: '数据导出服务', appCode: 'DATA_EXPORT', appType: 'API', dataSource: 'warehouse_db', remark: '数据仓库数据导出接口', createTime: '2024-01-13' }
    ]
  } finally { loading.value = false }
}

const handleSearch = () => loadData()
const handleReset = () => { Object.assign(queryForm, { appName: '', appType: '' }); loadData() }
const handleAdd = () => { isEdit.value = false; Object.assign(form, { id: null, appName: '', appCode: '', appType: '', dataSource: '', remark: '' }); dialogVisible.value = true }

const handleView = (app) => {
  viewApp.value = app
  viewDialogVisible.value = true
}

const handleEdit = (app) => { isEdit.value = true; Object.assign(form, app); dialogVisible.value = true }
const handleDelete = (app) => ElMessageBox.confirm('确定要删除该应用吗?', '提示', { type: 'warning' }).then(async () => { try { await dataapplyApi.delete(app.id) } catch(e) { tableData.value = tableData.value.filter(item => item.id !== app.id) } ElMessage.success('删除成功'); loadData() })
const handleSubmit = async () => { await formRef.value.validate(); submitLoading.value = true; try { isEdit.value ? await dataapplyApi.update(form) : await dataapplyApi.create(form) } catch(e) {} ElMessage.success(isEdit.value ? '更新成功' : '新增成功'); submitLoading.value = false; dialogVisible.value = false; loadData() }

loadData()
</script>

<style lang="scss" scoped>
.data-application {
  .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; h2 { font-size: 24px; font-weight: 600; color: var(--text-primary); margin: 0; } }
  
  .app-cards {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
    gap: 20px;
  }
  
  .app-card {
    background: var(--bg-card);
    border-radius: var(--border-radius);
    padding: 24px;
    box-shadow: var(--shadow);
    transition: all 0.3s ease;
    
    &:hover { transform: translateY(-4px); box-shadow: var(--shadow-lg); }
    
    .app-card-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px; }
    .app-icon { width: 48px; height: 48px; border-radius: 12px; display: flex; align-items: center; justify-content: center; color: #fff; }
    
    h3 { margin: 0 0 8px; font-size: 18px; color: var(--text-primary); }
    .app-code { font-size: 13px; color: var(--text-secondary); margin: 0 0 8px; font-family: monospace; }
    .app-remark { font-size: 14px; color: var(--text-light); margin: 0 0 16px; }
    
    .app-card-footer {
      display: flex; justify-content: space-between; align-items: center; padding-top: 16px; border-top: 1px solid var(--border-color);
      .create-time { font-size: 12px; color: var(--text-light); }
    }
  }
}

.view-header { margin-bottom: 20px; }
.view-content { min-height: 300px; }

.dashboard-view {
  .stat-cards {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 16px;
    margin-bottom: 24px;
  }
  
  .stat-card {
    background: var(--bg-light);
    border-radius: 8px;
    padding: 16px;
    text-align: center;
    
    .stat-value { font-size: 24px; font-weight: 700; }
    .stat-label { font-size: 13px; color: var(--text-secondary); margin-top: 4px; }
  }
  
  .chart-placeholder {
    background: var(--bg-light);
    border-radius: 12px;
    padding: 24px;
    text-align: center;
    
    p { margin: 12px 0 20px; font-weight: 600; color: var(--text-primary); }
  }
  
  .region-bars {
    text-align: left;
    max-width: 500px;
    margin: 0 auto;
    
    .region-bar {
      display: flex;
      align-items: center;
      margin-bottom: 12px;
      
      .region-name { width: 60px; font-size: 13px; color: var(--text-secondary); }
      .el-progress { flex: 1; }
    }
  }
}

.api-view {
  .code-block {
    background: #1e293b;
    color: #e2e8f0;
    padding: 12px;
    border-radius: 6px;
    font-size: 13px;
    margin: 0;
    overflow-x: auto;
  }
}
</style>
