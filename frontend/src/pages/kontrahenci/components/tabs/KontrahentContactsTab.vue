<template lang="pug">
  .q-pa-md
    q-inner-loading(:showing="loading")
    q-banner.br-red.text-negative(v-if="error") {{error}}
  q-table(
    :rows="osobyKontaktowe"
    :columns="columns"
    :loading="loading"
    rows-per-page-label="Wierszy na stronę"
    no-data-label="Brak osób kontaktowych"
    row-key="id"
    flat
    dense
  )
</template>

<script setup>
import { watch } from 'vue'
import { useOsobyKontaktowe } from '../../../../composables/useOsobyKontaktowe'

defineOptions({ name: 'KontrahentContactsTab' })
defineExpose({
  add,
  edit,
  remove,
})

function add() {
  console.log('Dodawanie osoby kontaktowej')
}

function edit() {
  console.log('Edytowanie osoby kontaktowej')
}

function remove() {
  console.log('Usuwanie osoby kontaktowej')
}

const props = defineProps({
  kontrahent: {
    type: Object,
    required: true,
  },
})

const columns = [
  { name: 'imie', label: 'Imię', field: 'imie', align: 'left' },
  { name: 'nazwisko', label: 'Nazwisko', field: 'nazwisko', align: 'left' },
  { name: 'stanowisko', label: 'Stanowisko', field: 'stanowisko', align: 'left' },
  { name: 'email', label: 'Email', field: 'email', align: 'left' },
  { name: 'telefon', label: 'Telefon', field: 'telefon', align: 'left' },
]

const { osobyKontaktowe, loading, error, loadOsobyKontaktowe } = useOsobyKontaktowe()

watch(
  () => props.kontrahent.id,
  (id) => loadOsobyKontaktowe(id),
  { immediate: true },
)
</script>
