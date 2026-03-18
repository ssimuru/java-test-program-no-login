import axios from 'axios'

const BASE = '/api/servers'

export default {
  findAll() {
    return axios.get(BASE)
  },

  create(serverInfo) {
    return axios.post(BASE, serverInfo)
  },

  update(id, serverInfo) {
    return axios.put(`${BASE}/${id}`, serverInfo)
  },

  remove(id) {
    return axios.delete(`${BASE}/${id}`)
  }
}
