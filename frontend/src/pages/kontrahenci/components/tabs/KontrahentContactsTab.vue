<template lang="pug">
  .q-pa-md
    | Osoby kontaktowe dla kontrahenta: {{ kontrahent?.nazwa }}
</template>

<script setup>
defineProps({
  kontrahent: {
    type: Object,
    required: true,
  },
})
</script>
