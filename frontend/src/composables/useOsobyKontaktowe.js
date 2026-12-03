import { ref, onScopeDispose } from 'vue'
import { osobaKontaktowaService } from '@/services/osobaKontaktowaService'

export function useOsobyKontaktowe() {
  const osobyKontaktowe = ref([])
  const loading = ref(false)
  const error = ref(null)

  let requestId = 0

  async function loadOsobyKontaktowe(kontrahentId) {
    const currentRequest = ++requestId

    osobyKontaktowe.value = []
    error.value = null

    if (kontrahentId == null) {
      loading.value = false
      return
    }

    loading.value = true

    try {
      const response = await osobaKontaktowaService.getAll(kontrahentId)
      console.log('response:', response)

      if (currentRequest !== requestId) return

      osobyKontaktowe.value = response.data
    } catch (err) {
      if (currentRequest !== requestId) return

      error.value = err.message

      console.error('Błąd pobierania osób kontaktowych:', err)
    } finally {
      if (currentRequest === requestId) {
        loading.value = false
      }
    }
  }

  onScopeDispose(() => {
    requestId++
  })

  return {
    osobyKontaktowe,
    loading,
    error,
    loadOsobyKontaktowe,
  }
}
