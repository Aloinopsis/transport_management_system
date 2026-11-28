<template lang="pug">
q-page
  TmsWorkspace(
    module-id="kontrahenci"
    search-placeholder="Szukaj kod, nazwa..."
    :actions="actions"
    :tabs="tabs"
    :detail-actions="detailActions"
    :splitter="42"
    @search="handleSearch"
    )
    //-  LEWY PANEL - LISTA KONTRAHENTÓW
    template(#list)
      .column.no-wrap.full-height
        q-banner.bg-red-1.text-negative(
          v-if="error"
          dense
        ) {{ error }}
      KontrahenciList(
        :kontrahenci="kontrahenci"
        @select="selectKontrahent"
      )

    //- PRAWY PANEL - SZCZEGÓŁY KONTRAHENTA

    template(#detail-content="{ activeTab }")
      .q-pa-md(v-if="selectedKontrahent")
        template(v-if="activeTab === 'profile'")
          .text-h6 {{ selectedKontrahent.nazwa }}
          q-separator.q-my-md

          div Kod: {{ selectedKontrahent.kod }}
          div NIP: {{ selectedKontrahent.nip }}
          div REGON: {{ selectedKontrahent.regon }}
          div Miasto: {{ selectedKontrahent.adresMiasto }}
          div Telefon: {{ selectedKontrahent.telefon }}
          div E-mail: {{ selectedKontrahent.email }}

        template(v-else)
          .text-grey
            | Zakładka w przygotowaniu: {{ activeTab }}

      .q-pa-md.text-grey(v-else)
        | Wybierz kontrahenta z listy.

  //- Formularz kontrahenta
  TmsFormDialog(
    v-model="formVisible"
    :title="formTitle"
    :submit-label="formSubmitLabel"
    :loading="formLoading"
    icon="business"
    size="lg"
    @submit="submitKontrahentForm"
    @cancel="closeKontrahentForm"
  )
    KontrahentForm(v-model="formKontrahent")
    template(#footer-left)
      .text-caption.text-grey
        | * Pola wymagane
    template(#actions)
      TmsButton(label="GUS")
      q-btn(
        label="GUS"
        icon="download"
        color="secondary"
      )
      q-btn(
        label="Wyczyść"
        icon="clear"
        color="primary"
      )
</template>

<script setup>
import { ref, computed } from 'vue'
import { useKontrahent } from '../../composables/useKontrahent.js'
import TmsWorkspace from '../../components/workspace/TmsWorkspace.vue'
import KontrahenciList from './components/KontrahenciList.vue'
import KontrahentForm from './components/KontrahentForm.vue'
import TmsFormDialog from '../../components/forms/TmsFormDialog.vue'
import TmsButton from '../../components/buttons/TmsButton.vue'
import { kontrahentService } from '@/services/kontrahentService'
import { useQuasar } from 'quasar'
// import KontrahenciDetails from './KontrahenciDetails.vue'

defineOptions({
  name: 'KontrahenciPage',
})

const { kontrahenci, error, loadKntList, refreshKntList } = useKontrahent()
const selectedKontrahent = ref(null)
const $q = useQuasar()

const actions = computed(() => [
  {
    name: 'add',
    label: 'Dodaj',
    icon: 'add',
    click: () => openKontrahentForm('create'),
  },
  {
    name: 'edit',
    label: 'Edytuj',
    icon: 'edit',
    disabled: !selectedKontrahent.value,
    click: () => openKontrahentForm('edit', selectedKontrahent.value),
  },
  {
    name: 'clone',
    label: 'Klonuj',
    icon: 'content_copy',
    disabled: !selectedKontrahent.value,
    click: () => openKontrahentForm('clone', selectedKontrahent.value),
  },
  {
    name: 'delete',
    label: 'Usuń',
    icon: 'delete',
    color: 'negative',
    disabled: !selectedKontrahent.value,
  },
  { name: 'filter', label: 'Filtry', icon: 'filter_alt' },
  { name: 'report', label: 'Raport', icon: 'bar_chart' },
  {
    name: 'refresh',
    label: 'Pobierz listę kontrahentów refreshem',
    icon: 'refresh',
    click: refreshKntList,
  },
])

const tabs = [
  { name: 'profile', label: 'Profil', icon: 'business' },
  { name: 'contacts', label: 'Osoby kontaktowe', icon: 'people' },
  { name: 'addresses', label: 'Adresy', icon: 'place' },
  { name: 'invoices', label: 'Faktury', icon: 'receipt_long' },
  { name: 'contracts', label: 'Umowy', icon: 'description' },
  { name: 'documents', label: 'Dokumenty', icon: 'folder' },
  { name: 'notes', label: 'Uwagi', icon: 'chat' },
  { name: 'history', label: 'Historia', icon: 'history' },
]

const detailActions = computed(() => ({
  profile: [
    {
      name: 'edit',
      label: 'Edytuj profil',
      icon: 'edit',
      click: () => editKontrahent(selectedKontrahent.value),
    },
  ],
  contacts: [
    { name: 'add', label: 'Dodaj osobę', icon: 'person_add' },
    { name: 'edit', label: 'Edytuj osobę', icon: 'edit' },
    { name: 'delete', label: 'Usuń osobę', icon: 'delete' },
  ],
  documents: [
    { name: 'upload', label: 'Dodaj dokument', icon: 'upload_file' },
    { name: 'download', label: 'Pobierz dokument', icon: 'download' },
  ],
}))

const formMode = ref('create')
const formKontrahent = ref(null)
const formVisible = ref(false)
const formLoading = ref(false)

const formTitle = computed(() => {
  const titles = {
    create: 'Dodawanie kontrahenta',
    edit: 'Edycja kontrahenta',
    clone: 'Klonowanie kontrahenta',
  }

  return titles[formMode.value]
})

function selectKontrahent(kontrahent) {
  selectedKontrahent.value = kontrahent
}

function handleSearch(value) {
  console.log('Wyszukiwanie kontrahentów:', value)
  loadKntList(value)
}

function editKontrahent(kontrahent) {
  console.log('Edytowanie kontrahenta:', kontrahent)
  openKontrahentForm('edit', kontrahent)
}

function openKontrahentForm(mode, kontrahent = null) {
  if (formVisible.value) return

  if (mode !== 'create' && !kontrahent) return

  formMode.value = mode

  const form = createEmptyKontrahent()

  if (mode === 'edit' || mode === 'clone') {
    Object.keys(form).forEach((key) => {
      form[key] = kontrahent[key] ?? form[key]
    })
  }

  if (mode === 'clone') {
    form.kod = ''
  }

  formKontrahent.value = form
  formVisible.value = true
}

function closeKontrahentForm() {
  if (formLoading.value) return
  formVisible.value = false
}

const formSubmitLabel = computed(() => {
  // create(formKontrahent.value )
  const labels = {
    create: 'Dodaj kontrahenta',
    edit: 'Zapisz zmiany',
    clone: 'Utwórz kopię',
  }

  return labels[formMode.value]
})

function createEmptyKontrahent() {
  return {
    kod: '',
    nazwa: '',
    nipKraj: '',
    nip: '',
    regon: '',
    vatEu: '',
    adresKodPocztowy: '',
    adresMiasto: '',
    adresUlica: '',
    adresNrBudynku: '',
    adresNrLokalu: '',
    email: '',
    telefon: '',
    website: '',
    status: 1,
    uwagi: '',
    typ: null,
  }
}

async function submitKontrahentForm() {
  if (formLoading.value) return

  formLoading.value = true

  try {
    if (formMode.value === 'edit') {
      await kontrahentService.update(selectedKontrahent.value.id, formKontrahent.value)
    } else {
      await kontrahentService.create(formKontrahent.value)
    }

    formVisible.value = false

    $q.notify({
      type: 'positive',
      message: 'Kontrahent dodany',
      position: 'top-right',
    })
  } catch (error) {
    console.log('%c Błąd zapisu kontrahenta:', 'color: red; font-size: 20px;', error)
    $q.notify({
      type: 'negative',
      message: error.response?.data?.message || 'Nie udało się dodać kontrahenta',
      position: 'top-right',
    })
  } finally {
    formLoading.value = false
  }

  if (!formVisible.value) {
    await refreshKntList()
  }
}
</script>

<style scoped lang="scss"></style>

// Brh49k9&c#fsi
