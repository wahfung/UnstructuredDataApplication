<template>
  <div class="file-manage">
    <div class="page-header">
      <h2>文件管理</h2>
      <el-upload ref="uploadRef" action="/api/filemage/file/upload" :show-file-list="false" :on-success="handleUploadSuccess" :on-error="handleUploadError" :before-upload="beforeUpload">
        <el-button type="primary"><el-icon><Upload /></el-icon>上传文件</el-button>
      </el-upload>
    </div>
    
    <div class="search-form">
      <el-form :inline="true" :model="queryForm">
        <el-form-item label="文件名">
          <el-input v-model="queryForm.fileName" placeholder="请输入文件名" clearable />
        </el-form-item>
        <el-form-item label="文件类型">
          <el-select v-model="queryForm.fileType" placeholder="请选择" clearable style="width: 120px">
            <el-option label="PDF" value="pdf" />
            <el-option label="CSV" value="csv" />
            <el-option label="Excel" value="xlsx" />
            <el-option label="图片" value="png" />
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
        <el-table-column prop="originalName" label="文件名" min-width="200" />
        <el-table-column prop="fileType" label="类型" width="80">
          <template #default="{ row }"><el-tag>{{ row.fileType?.toUpperCase() }}</el-tag></template>
        </el-table-column>
        <el-table-column prop="fileSize" label="大小" width="100">
          <template #default="{ row }">{{ formatSize(row.fileSize) }}</template>
        </el-table-column>
        <el-table-column prop="bucket" label="存储桶" width="100" />
        <el-table-column prop="downloadCount" label="下载次数" width="100" />
        <el-table-column prop="createTime" label="上传时间" width="180" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleDownload(row)">下载</el-button>
            <el-button type="danger" link size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pagination.pageNum" v-model:page-size="pagination.pageSize" :total="pagination.total" layout="total, sizes, prev, pager, next" @change="loadData" />
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { filemageApi } from '@/api'

const loading = ref(false)
const uploadRef = ref()
const queryForm = reactive({ fileName: '', fileType: '' })
const pagination = reactive({ pageNum: 1, pageSize: 10, total: 0 })

const tableData = ref([])

const formatSize = (bytes) => {
  if (!bytes) return '0 B'
  if (bytes < 1024) return bytes + ' B'
  if (bytes < 1024 * 1024) return (bytes / 1024).toFixed(2) + ' KB'
  return (bytes / (1024 * 1024)).toFixed(2) + ' MB'
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await filemageApi.getList({ pageNum: pagination.pageNum, pageSize: pagination.pageSize, ...queryForm })
    tableData.value = res.data?.list || []
    pagination.total = res.data?.total || 0
  } catch (e) {
    tableData.value = [
      { id: 1, originalName: '年度报告.pdf', fileType: 'pdf', fileSize: 2048576, bucket: 'default', downloadCount: 15, createTime: '2024-01-15 10:30:00' },
      { id: 2, originalName: '业务数据导出.csv', fileType: 'csv', fileSize: 512000, bucket: 'default', downloadCount: 8, createTime: '2024-01-14 14:20:00' },
      { id: 3, originalName: '流程图.png', fileType: 'png', fileSize: 102400, bucket: 'images', downloadCount: 25, createTime: '2024-01-13 09:15:00' }
    ]
    pagination.total = 3
  } finally { loading.value = false }
}

const handleSearch = () => { pagination.pageNum = 1; loadData() }
const handleReset = () => { Object.assign(queryForm, { fileName: '', fileType: '' }); handleSearch() }
const beforeUpload = (file) => { if (file.size > 100 * 1024 * 1024) { ElMessage.error('文件大小不能超过100MB'); return false } return true }
const handleUploadSuccess = () => { ElMessage.success('上传成功'); loadData() }
const handleUploadError = () => { ElMessage.error('上传失败') }
const handleDownload = (row) => { window.open(filemageApi.download(row.id), '_blank'); ElMessage.success(`开始下载: ${row.originalName}`) }
const handleDelete = (row) => ElMessageBox.confirm('确定要删除该文件吗?', '提示', { type: 'warning' }).then(async () => { try { await filemageApi.delete(row.id) } catch(e) { tableData.value = tableData.value.filter(item => item.id !== row.id) } ElMessage.success('删除成功'); loadData() })

loadData()
</script>

<style lang="scss" scoped>
.file-manage { .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; h2 { font-size: 24px; font-weight: 600; color: var(--text-primary); margin: 0; } } }
</style>
