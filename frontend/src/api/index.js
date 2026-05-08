import request from './request'

// 数据采集配置 API
export const datafetchApi = {
    getList: (params) => request.get('/datafetch/config/page', { params }),
    getById: (id) => request.get(`/datafetch/config/${id}`),
    create: (data) => request.post('/datafetch/config', data),
    update: (data) => request.put('/datafetch/config', data),
    delete: (id) => request.delete(`/datafetch/config/${id}`),
    execute: (id) => request.post(`/datafetch/config/${id}/execute`),
    updateStatus: (id, status) => request.put(`/datafetch/config/${id}/status/${status}`)
}

// 数据加工规则 API
export const datadealApi = {
    getList: (params) => request.get('/datadeal/rule/page', { params }),
    getById: (id) => request.get(`/datadeal/rule/${id}`),
    create: (data) => request.post('/datadeal/rule', data),
    update: (data) => request.put('/datadeal/rule', data),
    delete: (id) => request.delete(`/datadeal/rule/${id}`),
    execute: (id) => request.post(`/datadeal/rule/${id}/execute`),
    updateStatus: (id, status) => request.put(`/datadeal/rule/${id}/status/${status}`)
}

// 参数配置 API
export const paramconfApi = {
    getList: (params) => request.get('/paramconf/config/page', { params }),
    getById: (id) => request.get(`/paramconf/config/${id}`),
    getByKey: (key) => request.get(`/paramconf/config/key/${key}`),
    create: (data) => request.post('/paramconf/config', data),
    update: (data) => request.put('/paramconf/config', data),
    delete: (id) => request.delete(`/paramconf/config/${id}`),
    refresh: () => request.post('/paramconf/config/refresh')
}

// 文件管理 API
export const filemageApi = {
    getList: (params) => request.get('/filemage/file/page', { params }),
    upload: (file, bucket) => {
        const formData = new FormData()
        formData.append('file', file)
        if (bucket) formData.append('bucket', bucket)
        return request.post('/filemage/file/upload', formData, {
            headers: { 'Content-Type': 'multipart/form-data' }
        })
    },
    download: (id) => `/api/filemage/file/download/${id}`,
    delete: (id) => request.delete(`/filemage/file/${id}`)
}

// 数据应用 API
export const dataapplyApi = {
    getList: (params) => request.get('/dataapply/app/page', { params }),
    getById: (id) => request.get(`/dataapply/app/${id}`),
    create: (data) => request.post('/dataapply/app', data),
    update: (data) => request.put('/dataapply/app', data),
    delete: (id) => request.delete(`/dataapply/app/${id}`),
    execute: (id, params) => request.post(`/dataapply/app/${id}/query`, params || {}),
    updateStatus: (id, status) => request.put(`/dataapply/app/${id}/status/${status}`)
}
