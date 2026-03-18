<template>
  <div style="max-width: 700px; margin: 0 auto;">
    <h2 style="margin-bottom: 24px;">파일 업로드</h2>

    <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
      <el-form-item label="파일" prop="file">
        <el-upload
          drag
          :auto-upload="false"
          :limit="1"
          :on-change="handleFileChange"
          :on-remove="handleFileRemove"
        >
          <el-icon size="48"><UploadFilled /></el-icon>
          <div>파일을 드래그하거나 클릭하여 선택하세요</div>
        </el-upload>
      </el-form-item>

      <el-form-item label="사용 모델" prop="usedModel">
        <el-input v-model="form.usedModel" placeholder="예: GPT-4, Claude-3" />
      </el-form-item>

      <el-form-item label="검증 날짜" prop="validationDate">
        <el-date-picker
          v-model="form.validationDate"
          type="date"
          placeholder="날짜 선택"
          value-format="YYYY-MM-DD"
          style="width: 100%;"
        />
      </el-form-item>

      <el-form-item label="검증 결과" prop="validationResult">
        <el-input v-model="form.validationResult" placeholder="검증 결과를 입력하세요" />
      </el-form-item>

      <el-form-item label="특이사항">
        <el-input
          v-model="form.remarks"
          type="textarea"
          :rows="4"
          placeholder="특이사항을 입력하세요"
        />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="handleSubmit" :loading="uploading">등록</el-button>
        <el-button @click="$router.push('/files')">취소</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import fileApi from '../api/fileApi'

const router = useRouter()
const formRef = ref()
const uploading = ref(false)

const form = ref({
  file: null,
  usedModel: '',
  validationDate: '',
  validationResult: '',
  remarks: ''
})

const rules = {
  file:            [{ required: true, message: '파일을 선택하세요', trigger: 'change' }],
  usedModel:       [{ required: true, message: '사용 모델을 입력하세요', trigger: 'blur' }],
  validationDate:  [{ required: true, message: '검증 날짜를 선택하세요', trigger: 'change' }],
  validationResult:[{ required: true, message: '검증 결과를 입력하세요', trigger: 'blur' }]
}

const handleFileChange = (uploadFile) => {
  form.value.file = uploadFile.raw
}

const handleFileRemove = () => {
  form.value.file = null
}

const handleSubmit = async () => {
  await formRef.value.validate()
  uploading.value = true
  try {
    const formData = new FormData()
    formData.append('file', form.value.file)
    formData.append('usedModel', form.value.usedModel)
    formData.append('validationDate', form.value.validationDate)
    formData.append('validationResult', form.value.validationResult)
    formData.append('remarks', form.value.remarks)

    await fileApi.upload(formData)
    ElMessage.success('파일이 등록되었습니다.')
    router.push('/files')
  } catch {
    ElMessage.error('파일 등록에 실패했습니다.')
  } finally {
    uploading.value = false
  }
}
</script>
