<template lang="pug">
  q-dialog(
    v-model="visible"
    :maximized="maximized"
    persistent
    @hide="resetDialog"
  )
    q-card.tms-form-dialog.column.no-wrap(
      :style="dialogStyle"
    )
      //- NAGŁÓWEK
      q-card-section.tms-form-header.row.items-center.no-wrap
        q-icon.q-mr-md(
          v-if="icon"
          :name="icon"
          size="28px"
          color="primary"
        )

        .col
          .text-h6 {{ title }}
          .text-caption.text-grey(
            v-if="subtitle"
          ) {{ subtitle }}

        q-btn(
          v-if="maximizable"
          :icon="maximized ? 'fullscreen_exit' : 'fullscreen'"
          flat
          round
          dense
          @click="maximized = !maximized"
        )
          q-tooltip
            | {{ maximized ? 'Przywróć rozmiar' : 'Maksymalizuj' }}

        q-btn(
          icon="close"
          flat
          round
          dense
          :disable="loading"
          @click="cancel"
        )
          q-tooltip Zamknij

      q-separator

      //- FORMULARZ
      q-form.tms-form-container.col.column.no-wrap(
        @submit="submit"
      )
        //- PRZEWIJANA ZAWARTOŚĆ
        q-card-section.tms-form-content.col.scroll
          slot

        q-separator

        //- STAŁA DOLNA BELKA
        q-card-actions.tms-form-footer.row.items-center.no-wrap
          slot(name="footer-left")

          q-space

          slot(name="actions")

          q-btn(
            :label="cancelLabel"
            flat
            no-caps
            :disable="loading"
            @click="cancel"
          )

          q-btn(
            :label="submitLabel"
            icon="save"
            color="primary"
            type="submit"
            unelevated
            no-caps
            :loading="loading"
            :disable="submitDisabled || loading"
          )
</template>

<script setup>
import { ref, computed } from 'vue'

defineOptions({
  name: 'TmsFormDialog',
})

const visible = defineModel({
  type: Boolean,
  default: false,
})

const props = defineProps({
  title: {
    type: String,
    required: true,
  },
  subtitle: {
    type: String,
    default: '',
  },
  icon: {
    type: String,
    default: '',
  },
  size: {
    type: String,
    default: 'md',
    validator: (value) => ['xs', 'sm', 'md', 'lg', 'xl'].includes(value),
  },
  maximizable: {
    type: Boolean,
    default: true,
  },
  loading: {
    type: Boolean,
    default: false,
  },
  submitDisabled: {
    type: Boolean,
    default: false,
  },
  submitLabel: {
    type: String,
    default: 'Zapisz',
  },
  cancelLabel: {
    type: String,
    default: 'Anuluj',
  },
})

const emit = defineEmits(['submit', 'cancel'])

const maximized = ref(false)

const sizes = {
  xs: 400,
  sm: 600,
  md: 900,
  lg: 1200,
  xl: 1600,
}

const dialogStyle = computed(() => {
  if (maximized.value) {
    return {
      width: '100%',
      height: '100%',
      maxWidth: '100%',
      maxHeight: '100%',
    }
  }

  return {
    width: `${sizes[props.size]}px`,
    maxWidth: '96vw',
    maxHeight: '94vh',
  }
})

function submit() {
  if (props.loading || props.submitDisabled) return

  emit('submit')
}

function cancel() {
  if (props.loading) return

  emit('cancel')
}

function resetDialog() {
  maximized.value = false
}
</script>

<style scoped lang="scss">
.tms-form-dialog {
  overflow: hidden;
}

.tms-form-header {
  flex-shrink: 0;
  padding: 16px 24px;
}

.tms-form-container {
  min-height: 0;
  overflow: hidden;
}

.tms-form-content {
  min-height: 0;
  padding: 24px;
  overflow-y: auto;
}

.tms-form-footer {
  flex-shrink: 0;
  padding: 12px 24px;
  gap: 8px;
}
</style>
