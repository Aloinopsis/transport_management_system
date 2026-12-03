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
        :selected-id="selectedKontrahent?.id"
        @select="selectKontrahent"
      )

    //- PRAWY PANEL - TABKI

    template(#detail-content="{ activeTab }")
      component(
        v-if="selectedKontrahent"
        ref="activeTabRef"
        :is="getTabComponent(activeTab)"
        :kontrahent="selectedKontrahent"
      )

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
  TmsConfirmDialog(
    v-model="confirmVisible"
    title="Usuwanie kontrahenta"
    :message="confirmMessage"
    :loading="confirmLoading"
    icon="delete_forever"
    color="negative"
    cancel-label="Anuluj"
    ok-label="Usuń"
    @ok="confirmDelete"
    @cancel="closeDeleteDialog"
  )
</template>

<script setup>
import { ref, computed, defineAsyncComponent, watch } from 'vue'
import { useKontrahent } from '../../composables/useKontrahent.js'
import TmsWorkspace from '../../components/workspace/TmsWorkspace.vue'
import KontrahenciList from './components/KontrahenciList.vue'
import KontrahentForm from './components/KontrahentForm.vue'
import TmsFormDialog from '../../components/forms/TmsFormDialog.vue'
import TmsConfirmDialog from '../../components/forms/TmsConfirmDialog.vue'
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
const activeTabRef = ref(null)

const actions = computed(() => [
  {
    name: 'add',
    label: 'Dodaj',
    icon: 'add',
    color: 'green',
    click: () => openKontrahentForm('create'),
  },
  {
    name: 'edit',
    label: 'Edytuj',
    icon: 'edit',
    color: 'orange',
    disabled: !selectedKontrahent.value,
    click: () => openKontrahentForm('edit', selectedKontrahent.value),
  },
  {
    name: 'clone',
    label: 'Klonuj',
    icon: 'content_copy',
    color: 'blue',
    disabled: !selectedKontrahent.value,
    click: () => openKontrahentForm('clone', selectedKontrahent.value),
  },
  {
    name: 'delete',
    label: 'Usuń',
    icon: 'delete',
    color: 'red',
    disabled: !selectedKontrahent.value,
    click: () => openDeleteDialog(selectedKontrahent.value),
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
  {
    name: 'profile',
    label: 'Profil',
    icon: 'business',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentProfileTab.vue')),
  },
  {
    name: 'contacts',
    label: 'Osoby kontaktowe',
    icon: 'people',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentContactsTab.vue')),
  },
  {
    name: 'addresses',
    label: 'Adresy',
    icon: 'place',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentAddressesTab.vue')),
  },
  {
    name: 'invoices',
    label: 'Faktury',
    icon: 'receipt_long',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentInvoicesTab.vue')),
  },
  {
    name: 'contracts',
    label: 'Umowy',
    icon: 'description',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentContractsTab.vue')),
  },
  {
    name: 'documents',
    label: 'Dokumenty',
    icon: 'folder',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentDocumentsTab.vue')),
  },
  {
    name: 'notes',
    label: 'Uwagi',
    icon: 'chat',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentNotesTab.vue')),
  },
  {
    name: 'history',
    label: 'Historia',
    icon: 'history',
    component: defineAsyncComponent(() => import('./components/tabs/KontrahentHistoryTab.vue')),
  },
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
    {
      name: 'add',
      label: 'Dodaj osobę',
      icon: 'person_add',
      color: 'green',
      click: () => activeTabRef.value?.add?.(),
    },
    {
      name: 'edit',
      label: 'Edytuj osobę',
      icon: 'edit',
      color: 'orange',
      click: () => activeTabRef.value?.edit?.(),
    },
    {
      name: 'clone',
      label: 'Klonuj osobę',
      icon: 'content_copy',
      color: 'blue',
      click: () => activeTabRef.value?.clone?.(),
    },
    {
      name: 'delete',
      label: 'Usuń osobę',
      icon: 'delete',
      color: 'red',
      click: () => activeTabRef.value?.remove?.(),
    },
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
const confirmVisible = ref(false)
const confirmLoading = ref(false)
const kontrahentToDelete = ref(null)

const confirmMessage = computed(
  () => `Czy na pewno chcesz usunąć kontrahenta „${kontrahentToDelete.value?.nazwa ?? ''}”?`,
)

const formTitle = computed(() => {
  const titles = {
    create: 'Dodawanie kontrahenta',
    edit: 'Edycja kontrahenta',
    clone: 'Klonowanie kontrahenta',
  }

  return titles[formMode.value]
})

watch(
  kontrahenci,
  (list) => {
    selectedKontrahent.value =
      list.find((knt) => knt.id === selectedKontrahent.value?.id) ?? list[0] ?? null
  },
  { immediate: true },
)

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

function openDeleteDialog(kontrahent) {
  if (!kontrahent || confirmLoading.value) return

  kontrahentToDelete.value = kontrahent
  confirmVisible.value = true
}

// function closeDeleteDialog() {
//   if (confirmLoading.value) return

//   confirmVisible.value = false
//   kontrahentToDelete.value = null
// }

async function confirmDelete() {
  if (confirmLoading.value || !kontrahentToDelete.value) return

  const id = kontrahentToDelete.value.id

  confirmLoading.value = true

  try {
    await kontrahentService.delete(id)
  } catch (error) {
    console.error('Błąd usuwania kontrahenta:', error)

    $q.notify({
      type: 'negative',
      message: error.response?.data?.message || 'Nie udało się usunąć kontrahenta',
      position: 'top-right',
    })

    return
  } finally {
    confirmLoading.value = false
  }

  confirmVisible.value = false
  kontrahentToDelete.value = null

  if (selectedKontrahent.value?.id === id) {
    selectedKontrahent.value = null
  }

  $q.notify({
    type: 'positive',
    message: 'Kontrahent został usunięty',
    position: 'top-right',
  })

  try {
    await refreshKntList()
  } catch (error) {
    console.error('Błąd odświeżania listy:', error)

    $q.notify({
      type: 'warning',
      message: 'Kontrahent został usunięty, ale nie udało się odświeżyć listy',
      position: 'top-right',
    })
  }
}

function getTabComponent(tabName) {
  return tabs.find((tab) => tab.name === tabName)?.component
}
</script>

<style scoped lang="scss"></style>

<!-- $q.dialog({ title: 'Potwierdzenie', message: `Czy na pewno chcesz usunąć kontrahenta
${kontrahent.nazwa}?`, cancel: true, persistent: true, }).onOk(async () => { try { await
kontrahentService.delete(kontrahent.id) $q.notify({ type: 'positive', message: 'Kontrahent
usunięty', position: 'top-right', }) await refreshKntList() } catch (error) { console.log('%c Błąd
usuwania kontrahenta:', 'color: red; font-size: 20px;', error) $q.notify({ type: 'negative',
message: error.response?.data?.message || 'Nie udało się usunąć kontrahenta', position: 'top-right',
}) } }) -->
