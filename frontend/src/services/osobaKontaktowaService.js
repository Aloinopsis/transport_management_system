import api from './api'

const baseUrl = '/kontrahenci'

export const osobaKontaktowaService = {
  getAll(kontrahentId) {
    console.log('kontrahentId:', kontrahentId)
    return api.get(`${baseUrl}/${kontrahentId}/osoby-kontaktowe`)
  },

  getById(kontrahentId, id) {
    return api.get(`${baseUrl}/${kontrahentId}/osoby-kontaktowe/${id}`)
  },

  create(kontrahentId, data) {
    return api.post(`${baseUrl}/${kontrahentId}/osoby-kontaktowe`, data)
  },

  update(kontrahentId, id, data) {
    return api.put(`${baseUrl}/${kontrahentId}/osoby-kontaktowe/${id}`, data)
  },

  delete(kontrahentId, id) {
    return api.delete(`${baseUrl}/${kontrahentId}/osoby-kontaktowe/${id}`)
  },
}
