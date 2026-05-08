<template>
  <div class="login-page">
    <div class="login-container">
      <div class="login-left">
        <div class="brand">
          <el-icon :size="48"><DataAnalysis /></el-icon>
          <h1>非结构化数据应用平台</h1>
          <p>企业级数据采集、加工、管理一站式解决方案</p>
        </div>
        <div class="features">
          <div class="feature-item" v-for="f in features" :key="f.title">
            <el-icon :size="24"><component :is="f.icon" /></el-icon>
            <div>
              <h4>{{ f.title }}</h4>
              <span>{{ f.desc }}</span>
            </div>
          </div>
        </div>
      </div>
      
      <div class="login-right">
        <div class="login-form-wrapper">
          <h2>欢迎登录</h2>
          <p class="subtitle">请输入您的账号信息</p>
          
          <el-form ref="formRef" :model="form" :rules="rules" size="large">
            <el-form-item prop="username">
              <el-input v-model="form.username" placeholder="用户名" prefix-icon="User" />
            </el-form-item>
            
            <el-form-item prop="password">
              <el-input v-model="form.password" type="password" placeholder="密码" prefix-icon="Lock" show-password />
            </el-form-item>
            
            <el-form-item>
              <div class="form-options">
                <el-checkbox v-model="form.remember">记住我</el-checkbox>
                <el-link type="primary">忘记密码?</el-link>
              </div>
            </el-form-item>
            
            <el-form-item>
              <el-button type="primary" class="login-btn" :loading="loading" @click="handleLogin">
                登录
              </el-button>
            </el-form-item>
          </el-form>
          
          <div class="login-footer">
            <span>测试账号: admin / 123456</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const router = useRouter()
const formRef = ref()
const loading = ref(false)

const form = reactive({
  username: '',
  password: '',
  remember: false
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const features = [
  { icon: 'Download', title: '数据采集', desc: '多源异构数据自动采集' },
  { icon: 'Operation', title: '数据加工', desc: '灵活的数据清洗转换' },
  { icon: 'Folder', title: '文件管理', desc: '海量文件安全存储' },
  { icon: 'DataAnalysis', title: '数据应用', desc: '可视化数据分析展示' }
]

const handleLogin = async () => {
  await formRef.value.validate()
  loading.value = true
  
  setTimeout(() => {
    loading.value = false
    localStorage.setItem('token', 'demo-token')
    ElMessage.success('登录成功')
    router.push('/dashboard')
  }, 1000)
}
</script>

<style lang="scss" scoped>
.login-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-container {
  display: flex;
  width: 100%;
  max-width: 1000px;
  background: var(--bg-card);
  border-radius: var(--border-radius-lg);
  box-shadow: var(--shadow-xl);
  overflow: hidden;
}

.login-left {
  flex: 1;
  background: linear-gradient(135deg, #1e293b 0%, #0f172a 100%);
  padding: 48px;
  color: #fff;
  display: flex;
  flex-direction: column;
  
  .brand {
    margin-bottom: 48px;
    
    h1 {
      font-size: 28px;
      margin: 16px 0 8px;
    }
    
    p {
      color: #94a3b8;
      font-size: 14px;
    }
  }
  
  .features {
    flex: 1;
    display: flex;
    flex-direction: column;
    justify-content: center;
    gap: 24px;
    
    .feature-item {
      display: flex;
      align-items: flex-start;
      gap: 16px;
      
      .el-icon {
        background: rgba(255, 255, 255, 0.1);
        padding: 8px;
        border-radius: 8px;
      }
      
      h4 {
        margin: 0 0 4px;
        font-size: 16px;
      }
      
      span {
        color: #94a3b8;
        font-size: 13px;
      }
    }
  }
}

.login-right {
  flex: 1;
  padding: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  
  .login-form-wrapper {
    width: 100%;
    max-width: 360px;
    
    h2 {
      font-size: 28px;
      color: var(--text-primary);
      margin-bottom: 8px;
    }
    
    .subtitle {
      color: var(--text-secondary);
      margin-bottom: 32px;
    }
    
    .form-options {
      display: flex;
      justify-content: space-between;
      width: 100%;
    }
    
    .login-btn {
      width: 100%;
      height: 48px;
      font-size: 16px;
    }
    
    .login-footer {
      text-align: center;
      margin-top: 24px;
      color: var(--text-light);
      font-size: 13px;
    }
  }
}

@media (max-width: 768px) {
  .login-left {
    display: none;
  }
  
  .login-right {
    padding: 32px;
  }
}
</style>
