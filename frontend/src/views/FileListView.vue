<template>
  <div>
    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px;">
      <h2>파일 목록</h2>
      <el-button type="primary" :icon="Plus" @click="$router.push('/files/upload')">파일 등록</el-button>
    </div>

    <el-table :data="files" stripe border v-loading="loading">
      <el-table-column prop="originalFileName" label="파일명" min-width="200" />
      <el-table-column prop="usedModel"        label="사용 모델" width="150" />
      <el-table-column prop="validationDate"   label="검증 날짜" width="120" />
      <el-table-column prop="validationResult" label="검증 결과" width="150" />
      <el-table-column prop="remarks"          label="특이사항" min-width="200" show-overflow-tooltip />
      <el-table-column prop="createdAt"        label="등록일시" width="160" />
      <el-table-column label="" width="120" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" size="small" @click="openTransferModal(row)">
            업로드
          </el-button>
          <el-button type="danger" size="small" @click="handleDelete(row)">
            삭제
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <ServerSelectModal
      v-model="modalVisible"
      :file="selectedFile"
      @transferred="handleTransferred"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import fileApi from '../api/fileApi'
import ServerSelectModal from '../components/ServerSelectModal.vue'

const files = ref([])
const loading = ref(false)
const modalVisible = ref(false)
const selectedFile = ref(null)

const loadFiles = async () => {
  loading.value = true
  try {
    const res = await fileApi.findAll()
    files.value = res.data
  } catch {
    ElMessage.error('파일 목록 조회에 실패했습니다.')
  } finally {
    loading.value = false
  }
}

const openTransferModal = (file) => {
  selectedFile.value = file
  modalVisible.value = true
}

const handleDelete = async (file) => {
  await ElMessageBox.confirm(`"${file.originalFileName}" 파일을 삭제하시겠습니까?`, '삭제 확인', {
    type: 'warning'
  })
  await fileApi.remove(file.id)
  ElMessage.success('삭제되었습니다.')
  loadFiles()
}

const handleTransferred = () => {
  ElMessage.success('파일 전송이 완료되었습니다.')
}

onMounted(loadFiles)
</script>
