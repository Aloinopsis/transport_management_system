<template lang="pug">
  .q-pa-md
    | Profil kontrahenta: {{ kontrahent?.nazwa }}
</template>

<script setup>
defineProps({
  kontrahent: {
    type: Object,
    required: true,
  },
})
</script>
