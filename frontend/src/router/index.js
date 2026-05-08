import { createRouter, createWebHistory } from 'vue-router'

const routes = [
    {
        path: '/',
        component: () => import('@/layouts/MainLayout.vue'),
        redirect: '/dashboard',
        children: [
            {
                path: 'dashboard',
                name: 'Dashboard',
                component: () => import('@/views/Dashboard.vue'),
                meta: { title: '工作台', icon: 'Odometer' }
            },
            {
                path: 'datafetch',
                name: 'DataFetch',
                component: () => import('@/views/datafetch/DataFetchConfig.vue'),
                meta: { title: '数据采集', icon: 'Download' }
            },
            {
                path: 'datadeal',
                name: 'DataDeal',
                component: () => import('@/views/datadeal/DataDealRule.vue'),
                meta: { title: '数据加工', icon: 'Operation' }
            },
            {
                path: 'paramconf',
                name: 'ParamConf',
                component: () => import('@/views/paramconf/ParamConfig.vue'),
                meta: { title: '参数配置', icon: 'Setting' }
            },
            {
                path: 'filemage',
                name: 'FileMage',
                component: () => import('@/views/filemage/FileManage.vue'),
                meta: { title: '文件管理', icon: 'Folder' }
            },
            {
                path: 'dataapply',
                name: 'DataApply',
                component: () => import('@/views/dataapply/DataApplication.vue'),
                meta: { title: '数据应用', icon: 'DataAnalysis' }
            }
        ]
    },
    {
        path: '/login',
        name: 'Login',
        component: () => import('@/views/Login.vue'),
        meta: { title: '登录' }
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

router.beforeEach((to, from, next) => {
    document.title = to.meta.title ? `${to.meta.title} - 非结构化数据应用平台` : '非结构化数据应用平台'
    next()
})

export default router
