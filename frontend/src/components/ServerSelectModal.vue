<template>
  <el-dialog
    v-model="visible"
    title="전송할 서버 선택"
    width="480px"
    @open="loadServers"
  >
    <div v-if="file" style="margin-bottom: 16px; color: #606266;">
      파일: <strong>{{ file.originalFileName }}</strong>
    </div>

    <div v-loading="loading">
      <el-checkbox-group v-model="selectedServerIds" style="display: flex; flex-direction: column; gap: 8px;">
        <el-checkbox v-for="server in servers" :key="server.id" :label="server.id">
          <span>{{ server.serverName }}</span>
          <span style="color: #909399; font-size: 12px; margin-left: 8px;">
            {{ server.host }}:{{ server.port }} ({{ server.remotePath }})
          </span>
        </el-checkbox>
      </el-checkbox-group>
      <el-empty v-if="!loading && servers.length === 0" description="등록된 서버가 없습니다." />
    </div>

    <!-- 전송 결과 -->
    <div v-if="results.length > 0" style="margin-top: 16px;">
      <el-divider content-position="left">전송 결과</el-divider>
      <el-table :data="results" size="small" border>
        <el-table-column prop="serverName" label="서버" />
        <el-table-column label="결과" width="80">
          <template #default="{ row }">
            <el-tag :type="row.success ? 'success' : 'danger'" size="small">
              {{ row.success ? '성공' : '실패' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="message" label="메시지" show-overflow-tooltip />
      </el-table>
    </div>

    <template #footer>
      <el-button @click="visible = false">닫기</el-button>
      <el-button
        type="primary"
        @click="handleTransfer"
        :loading="transferring"
        :disabled="selectedServerIds.length === 0"
      >
        전송 ({{ selectedServerIds.length }}개 서버)
      </el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import serverApi from '../api/serverApi'
import fileApi from '../api/fileApi'

const props = defineProps({
  modelValue: Boolean,
  file: Object
})
const emit = defineEmits(['update:modelValue', 'transferred'])

const visible = computed({
  get: () => props.modelValue,
  set: (v) => emit('update:modelValue', v)
})

const servers = ref([])
const loading = ref(false)
const transferring = ref(false)
const selectedServerIds = ref([])
const results = ref([])

const loadServers = async () => {
  loading.value = true
  selectedServerIds.value = []
  results.value = []
  try {
    const res = await serverApi.findAll()
    servers.value = res.data
  } catch {
    ElMessage.error('서버 목록을 불러오지 못했습니다.')
  } finally {
    loading.value = false
  }
}

const handleTransfer = async () => {
  if (!props.file || selectedServerIds.value.length === 0) return
  transferring.value = true
  try {
    const res = await fileApi.transfer(props.file.id, selectedServerIds.value)
    results.value = res.data
    const failed = results.value.filter(r => !r.success).length
    if (failed === 0) {
      ElMessage.success('모든 서버에 전송이 완료되었습니다.')
      emit('transferred')
    } else {
      ElMessage.warning(`${results.value.length - failed}개 성공, ${failed}개 실패`)
    }
  } catch {
    ElMessage.error('전송 중 오류가 발생했습니다.')
  } finally {
    transferring.value = false
  }
}
</script>
