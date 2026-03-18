import axios from 'axios'

const BASE = '/api/files'

export default {
  findAll() {
    return axios.get(BASE)
  },

  upload(formData) {
    return axios.post(BASE, formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  },

  transfer(fileId, serverIds) {
    return axios.post(`${BASE}/transfer`, { fileId, serverIds })
  },

  remove(id) {
    return axios.delete(`${BASE}/${id}`)
  }
}
