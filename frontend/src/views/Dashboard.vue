<template>
  <div class="dashboard">
    <!-- 统计卡片 -->
    <div class="stat-cards">
      <div class="stat-card" v-for="stat in stats" :key="stat.title">
        <div class="stat-icon" :style="{ background: stat.gradient }">
          <el-icon :size="28"><component :is="stat.icon" /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">{{ stat.value }}</div>
          <div class="stat-title">{{ stat.title }}</div>
        </div>
      </div>
    </div>
    
    <!-- 图表区域 -->
    <div class="chart-section">
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>数据采集趋势</span>
            <el-radio-group v-model="timeRange" size="small">
              <el-radio-button label="week">近7天</el-radio-button>
              <el-radio-button label="month">近30天</el-radio-button>
            </el-radio-group>
          </div>
        </template>
        <div class="chart-placeholder">
          <div class="chart-bar" v-for="(item, index) in chartData" :key="index" :style="{ height: item.value + '%' }">
            <span class="bar-label">{{ item.label }}</span>
          </div>
        </div>
      </el-card>
      
      <el-card class="chart-card">
        <template #header>
          <div class="card-header">
            <span>模块使用统计</span>
          </div>
        </template>
        <div class="module-stats">
          <div class="module-item" v-for="module in modules" :key="module.name">
            <div class="module-info">
              <el-icon :color="module.color"><component :is="module.icon" /></el-icon>
              <span>{{ module.name }}</span>
            </div>
            <el-progress :percentage="module.percent" :color="module.color" :stroke-width="8" />
          </div>
        </div>
      </el-card>
    </div>
    
    <!-- 最近活动 -->
    <el-card class="activity-card">
      <template #header>
        <span>最近活动</span>
      </template>
      <el-timeline>
        <el-timeline-item
          v-for="activity in activities"
          :key="activity.id"
          :timestamp="activity.time"
          :type="activity.type"
          placement="top"
        >
          {{ activity.content }}
        </el-timeline-item>
      </el-timeline>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const timeRange = ref('week')

const stats = [
  { title: '采集配置', value: '12', icon: 'Download', gradient: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' },
  { title: '加工规则', value: '28', icon: 'Operation', gradient: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' },
  { title: '文件数量', value: '156', icon: 'Folder', gradient: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)' },
  { title: '数据应用', value: '8', icon: 'DataAnalysis', gradient: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)' }
]

const chartData = [
  { label: '周一', value: 65 },
  { label: '周二', value: 80 },
  { label: '周三', value: 55 },
  { label: '周四', value: 90 },
  { label: '周五', value: 70 },
  { label: '周六', value: 45 },
  { label: '周日', value: 60 }
]

const modules = [
  { name: '数据采集', percent: 78, color: '#667eea', icon: 'Download' },
  { name: '数据加工', percent: 65, color: '#f5576c', icon: 'Operation' },
  { name: '参数配置', percent: 42, color: '#00f2fe', icon: 'Setting' },
  { name: '文件管理', percent: 88, color: '#43e97b', icon: 'Folder' },
  { name: '数据应用', percent: 55, color: '#ffa726', icon: 'DataAnalysis' }
]

const activities = [
  { id: 1, content: '执行数据采集任务 "MySQL业务数据采集"', time: '10分钟前', type: 'primary' },
  { id: 2, content: '新增加工规则 "数据清洗-去重"', time: '30分钟前', type: 'success' },
  { id: 3, content: '上传文件 "年度报告.pdf"', time: '1小时前', type: 'info' },
  { id: 4, content: '更新参数配置 "upload.max.size"', time: '2小时前', type: 'warning' }
]
</script>

<style lang="scss" scoped>
.dashboard {
  .stat-cards {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 20px;
    margin-bottom: 24px;
    
    @media (max-width: 1200px) {
      grid-template-columns: repeat(2, 1fr);
    }
  }
  
  .stat-card {
    background: var(--bg-card);
    border-radius: var(--border-radius);
    padding: 24px;
    display: flex;
    align-items: center;
    gap: 16px;
    box-shadow: var(--shadow);
    transition: all 0.3s ease;
    
    &:hover {
      transform: translateY(-4px);
      box-shadow: var(--shadow-lg);
    }
    
    .stat-icon {
      width: 56px;
      height: 56px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      color: #fff;
    }
    
    .stat-info {
      .stat-value {
        font-size: 28px;
        font-weight: 700;
        color: var(--text-primary);
      }
      
      .stat-title {
        font-size: 14px;
        color: var(--text-secondary);
        margin-top: 4px;
      }
    }
  }
  
  .chart-section {
    display: grid;
    grid-template-columns: 2fr 1fr;
    gap: 20px;
    margin-bottom: 24px;
    
    @media (max-width: 1200px) {
      grid-template-columns: 1fr;
    }
  }
  
  .chart-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      font-weight: 600;
    }
    
    .chart-placeholder {
      height: 280px;
      display: flex;
      align-items: flex-end;
      justify-content: space-around;
      padding: 20px 0;
      
      .chart-bar {
        width: 40px;
        background: linear-gradient(180deg, #667eea 0%, #764ba2 100%);
        border-radius: 4px 4px 0 0;
        position: relative;
        transition: height 0.5s ease;
        
        .bar-label {
          position: absolute;
          bottom: -24px;
          left: 50%;
          transform: translateX(-50%);
          font-size: 12px;
          color: var(--text-secondary);
        }
      }
    }
    
    .module-stats {
      .module-item {
        margin-bottom: 20px;
        
        &:last-child {
          margin-bottom: 0;
        }
        
        .module-info {
          display: flex;
          align-items: center;
          gap: 8px;
          margin-bottom: 8px;
          font-size: 14px;
          color: var(--text-primary);
        }
      }
    }
  }
  
  .activity-card {
    :deep(.el-timeline) {
      padding-left: 0;
    }
  }
}
</style>
