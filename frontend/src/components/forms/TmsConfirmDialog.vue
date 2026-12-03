<template lang="pug">
  q-dialog(
    v-model="model"
    persistent
  )
    q-card.tms-confirm-dialog
      q-card-section.row.items-center.q-gutter-sm
        q-icon(
          :name="icon"
          :color="color"
          size="28px"
        )
        .text-h6 {{ title }}

      q-separator

      q-card-section
        div {{ message }}

      q-card-actions(align="right")
        q-btn(
          :label="cancelLabel"
          :disable="loading"
          flat
          no-caps
          @click="cancel"
        )

        q-btn(
          :label="okLabel"
          :color="color"
          :loading="loading"
          unelevated
          no-caps
          @click="confirm"
        )
</template>

<script setup>
const model = defineModel({
  type: Boolean,
  default: false,
})

defineProps({
  title: {
    type: String,
    default: 'Potwierdzenie',
  },
  message: {
    type: String,
    default: 'Czy na pewno chcesz wykonać tę operację?',
  },
  icon: {
    type: String,
    default: 'warning_amber',
  },
  color: {
    type: String,
    default: 'negative',
  },
  cancelLabel: {
    type: String,
    default: 'Anuluj',
  },
  okLabel: {
    type: String,
    default: 'Potwierdź',
  },
  loading: {
    type: Boolean,
    default: false,
  },
})

const emit = defineEmits(['ok', 'cancel'])

function confirm() {
  emit('ok')
}

function cancel() {
  model.value = false
  emit('cancel')
}
</script>

<style scoped lang="scss">
.tms-confirm-dialog {
  width: 440px;
  max-width: 90vw;
}
</style>
