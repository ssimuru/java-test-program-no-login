<template>
  <div>
    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px;">
      <h2>서버 관리</h2>
      <el-button type="primary" :icon="Plus" @click="openDialog(null)">서버 등록</el-button>
    </div>

    <el-table :data="servers" stripe border v-loading="loading">
      <el-table-column prop="serverName"  label="서버명" width="160" />
      <el-table-column prop="host"        label="호스트" min-width="180" />
      <el-table-column prop="port"        label="포트" width="80" />
      <el-table-column prop="username"    label="계정" width="120" />
      <el-table-column prop="remotePath"  label="원격 경로" min-width="200" show-overflow-tooltip />
      <el-table-column prop="description" label="설명" min-width="160" show-overflow-tooltip />
      <el-table-column label="" width="160" fixed="right">
        <template #default="{ row }">
          <el-button type="warning" size="small" @click="openDialog(row)">수정</el-button>
          <el-button type="danger"  size="small" @click="handleDelete(row)">삭제</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 등록/수정 다이얼로그 -->
    <el-dialog
      v-model="dialogVisible"
      :title="editTarget ? '서버 수정' : '서버 등록'"
      width="500px"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="서버명" prop="serverName">
          <el-input v-model="form.serverName" />
        </el-form-item>
        <el-form-item label="호스트" prop="host">
          <el-input v-model="form.host" />
        </el-form-item>
        <el-form-item label="포트" prop="port">
          <el-input-number v-model="form.port" :min="1" :max="65535" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="계정" prop="username">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item label="비밀번호" prop="password">
          <el-input v-model="form.password" type="password" show-password />
        </el-form-item>
        <el-form-item label="원격 경로" prop="remotePath">
          <el-input v-model="form.remotePath" placeholder="/home/user/uploads" />
        </el-form-item>
        <el-form-item label="설명">
          <el-input v-model="form.description" type="textarea" :rows="2" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">취소</el-button>
        <el-button type="primary" @click="handleSave" :loading="saving">저장</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import serverApi from '../api/serverApi'

const servers = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const saving = ref(false)
const editTarget = ref(null)
const formRef = ref()

const defaultForm = () => ({ serverName: '', host: '', port: 22, username: '', password: '', remotePath: '', description: '' })
const form = ref(defaultForm())

const rules = {
  serverName: [{ required: true, message: '서버명을 입력하세요', trigger: 'blur' }],
  host:       [{ required: true, message: '호스트를 입력하세요', trigger: 'blur' }],
  port:       [{ required: true, message: '포트를 입력하세요', trigger: 'blur' }],
  username:   [{ required: true, message: '계정을 입력하세요', trigger: 'blur' }],
  password:   [{ required: true, message: '비밀번호를 입력하세요', trigger: 'blur' }],
  remotePath: [{ required: true, message: '원격 경로를 입력하세요', trigger: 'blur' }]
}

const loadServers = async () => {
  loading.value = true
  try {
    const res = await serverApi.findAll()
    servers.value = res.data
  } catch {
    ElMessage.error('서버 목록 조회에 실패했습니다.')
  } finally {
    loading.value = false
  }
}

const openDialog = (server) => {
  editTarget.value = server
  form.value = server ? { ...server } : defaultForm()
  dialogVisible.value = true
}

const handleSave = async () => {
  await formRef.value.validate()
  saving.value = true
  try {
    if (editTarget.value) {
      await serverApi.update(editTarget.value.id, form.value)
      ElMessage.success('서버 정보가 수정되었습니다.')
    } else {
      await serverApi.create(form.value)
      ElMessage.success('서버가 등록되었습니다.')
    }
    dialogVisible.value = false
    loadServers()
  } catch {
    ElMessage.error('저장에 실패했습니다.')
  } finally {
    saving.value = false
  }
}

const handleDelete = async (server) => {
  await ElMessageBox.confirm(`"${server.serverName}" 서버를 삭제하시겠습니까?`, '삭제 확인', { type: 'warning' })
  await serverApi.remove(server.id)
  ElMessage.success('삭제되었습니다.')
  loadServers()
}

onMounted(loadServers)
</script>
