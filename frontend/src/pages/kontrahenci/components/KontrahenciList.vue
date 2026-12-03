<template lang="pug">
.column.no-wrap.full-height
  q-table.col.tms-table(
    title="Lista kontrahentów"
    row-key="id"
    :rows="kontrahenci"
    :columns="columns"
    :loading="loading"
    :pagination="pagination"
    :rows-per-page-options="[10, 20, 50, 100]"
    :table-row-class-fn="getRowClass"
    binary-state-sort
    flat
    dense
    virtual-scroll``
    @request="emit('request', $event)"
    @row-click="selectRow"
  )
    template(#body-cell-status="props")
      q-td(:props="props")
        q-badge(
          :color="props.value === 1 ? 'positive' : 'negative'"
        ) {{ props.value === 1 ? 'Aktywny' : 'Nieaktywny' }}

    template(#no-data)
      .full-width.text-center.q-pa-md.text-grey
        | Brak kontrahentów do wyświetlenia
</template>

<script setup>
const props = defineProps({
  kontrahenci: {
    type: Array,
    default: () => [],
  },
  loading: {
    type: Boolean,
    default: false,
  },
  pagination: {
    type: Object,
    required: true,
  },
  selectedId: {
    type: Number,
    default: null,
  },
})

const emit = defineEmits(['select', 'request'])

const columns = [
  {
    name: 'id',
    label: 'Id',
    field: 'id',
    align: 'left',
    sortable: true,
  },
  {
    name: 'kod',
    label: 'Kod',
    field: 'kod',
    align: 'left',
    sortable: true,
  },
  {
    name: 'nazwa',
    label: 'Nazwa',
    field: 'nazwa',
    align: 'left',
    sortable: true,
  },
  {
    name: 'nip',
    label: 'NIP',
    field: 'nip',
    align: 'left',
    sortable: true,
  },
  {
    name: 'miasto',
    label: 'Miasto',
    field: 'adresMiasto',
    align: 'left',
    sortable: true,
  },
  {
    name: 'telefon',
    label: 'Telefon',
    field: 'telefon',
    align: 'left',
  },
  {
    name: 'email',
    label: 'E-mail',
    field: 'email',
    align: 'left',
  },
  {
    name: 'status',
    label: 'Status',
    field: 'status',
    align: 'center',
    sortable: true,
  },
  {
    name: 'typ',
    label: 'Typ',
    field: (row) => row.typ?.nazwa ?? '',
    align: 'center',
    sortable: true,
  },
]

function selectRow(event, row) {
  emit('select', row)
}

function getRowClass(row) {
  return row.id === props.selectedId ? 'selected-row' : ''
}
</script>
