<template lang="pug">
  .column.q-gutter-y-lg

    //- DANE PODSTAWOWE
    section
      .text-subtitle1.text-weight-medium.q-mb-md
        | Dane podstawowe

      .row.q-col-gutter-md
        .col-12.col-md-3
          q-input(
            v-model="model.kod"
            label="Kod kontrahenta *"
            outlined
            dense
            maxlength="50"
            :rules="[required]"
          )

        .col-12.col-md-9
          q-input(
            v-model="model.nazwa"
            label="Nazwa kontrahenta *"
            outlined
            dense
            maxlength="200"
            :rules="[required]"
          )

        .col-12.col-md-2
          q-input(
            v-model="model.nipKraj"
            label="Kraj NIP"
            outlined
            dense
            maxlength="2"
          )

        .col-12.col-md-4
          q-input(
            v-model="model.nip"
            label="NIP"
            outlined
            dense
            maxlength="20"
          )

        .col-12.col-md-3
          q-input(
            v-model="model.regon"
            label="REGON"
            outlined
            dense
            maxlength="20"
          )

        .col-12.col-md-3
          q-input(
            v-model="model.vatEu"
            label="VAT EU"
            outlined
            dense
            maxlength="20"
          )

        .col-12.col-md-4
          q-select(
            v-model="model.status"
            :options="statusOptions"
            label="Status"
            outlined
            dense
            emit-value
            map-options
          )

        .col-12.col-md-4
          q-select(
            v-model="model.typ"
            :options="typOptions"
            option-value="id"
            option-label="nazwa"
            label="Typ"
            outlined
            dense
            clearable
          )

    q-separator

    //- ADRES
    section
      .text-subtitle1.text-weight-medium.q-mb-md
        | Adres siedziby

      .row.q-col-gutter-md
        .col-12.col-md-3
          q-input(
            v-model="model.adresKodPocztowy"
            label="Kod pocztowy"
            outlined
            dense
            maxlength="20"
          )

        .col-12.col-md-9
          q-input(
            v-model="model.adresMiasto"
            label="Miasto"
            outlined
            dense
            maxlength="100"
          )

        .col-12.col-md-8
          q-input(
            v-model="model.adresUlica"
            label="Ulica"
            outlined
            dense
            maxlength="100"
          )

        .col-6.col-md-2
          q-input(
            v-model="model.adresNrBudynku"
            label="Nr budynku"
            outlined
            dense
            maxlength="20"
          )

        .col-6.col-md-2
          q-input(
            v-model="model.adresNrLokalu"
            label="Nr lokalu"
            outlined
            dense
            maxlength="20"
          )

    q-separator

    //- DANE KONTAKTOWE
    section
      .text-subtitle1.text-weight-medium.q-mb-md
        | Dane kontaktowe

      .row.q-col-gutter-md
        .col-12.col-md-3
          q-input(
            v-model="model.telefon"
            label="Telefon"
            outlined
            dense
            type="tel"
            maxlength="30"
          )

        .col-12.col-md-5
          q-input(
            v-model="model.email"
            label="E-mail"
            outlined
            dense
            type="email"
            maxlength="254"
            :rules="[validEmail]"
          )

        .col-12.col-md-4
          q-input(
            v-model="model.website"
            label="Strona internetowa"
            outlined
            dense
            maxlength="254"
          )

    q-separator

    //- INFORMACJE DODATKOWE
    section
      .text-subtitle1.text-weight-medium.q-mb-md
        | Informacje dodatkowe

      q-input(
        v-model="model.uwagi"
        label="Uwagi"
        type="textarea"
        outlined
        rows="3"
      )
</template>

<script setup>
defineOptions({
  name: 'KontrahentForm',
})

const model = defineModel({
  type: Object,
  required: true,
})

const statusOptions = [
  { label: 'Aktywny', value: 1 },
  { label: 'Nieaktywny', value: 0 },
]

const required = (value) => !!String(value ?? '').trim() || 'Pole wymagane'

const validEmail = (value) =>
  !value || /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value) || 'Nieprawidłowy adres e-mail'
</script>
