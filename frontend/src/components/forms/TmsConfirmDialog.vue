<template lang="pug">
  q-dialog(v-model="isDialogOpen")
    q-card
      q-card-section
        p Potwierdź akcję
      q-card-actions
        q-btn(label="Anuluj" color="primary" @click="isDialogOpen = false")
        q-btn(label="Potwierdź" color="primary" @click="confirmAction")
</template>
<script setup>
import { ref } from 'vue'

const isDialogOpen = ref(false)

function confirmAction() {
  // Tutaj dodaj logikę potwierdzenia akcji
  isDialogOpen.value = false
}
</script>
<style lang="css"></style>
