import { createRouter, createWebHistory } from 'vue-router'
import FileListView from '../views/FileListView.vue'
import FileUploadView from '../views/FileUploadView.vue'
import ServerManageView from '../views/ServerManageView.vue'

const routes = [
  { path: '/', redirect: '/files' },
  { path: '/files', component: FileListView },
  { path: '/files/upload', component: FileUploadView },
  { path: '/servers', component: ServerManageView }
]

export default createRouter({
  history: createWebHistory(),
  routes
})
