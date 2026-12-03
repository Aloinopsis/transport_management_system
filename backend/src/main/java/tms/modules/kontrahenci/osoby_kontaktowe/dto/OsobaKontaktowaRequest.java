package tms.modules.kontrahenci.osoby_kontaktowe.dto;

import jakarta.validation.constraints.*;

public record OsobaKontaktowaRequest(

        @NotBlank
        @Size(max = 100)
        String imie,

        @Size(max = 100)
        String nazwisko,

        @Size(max = 150)
        String stanowisko,

        @Size(max = 150)
        String dzial,

        @Email
        @Size(max = 255)
        String email,

        @Size(max = 30)
        String telefon,

        @Size(max = 30)
        String telefonDodatkowy,

        @NotNull
        @Min(0)
        @Max(1)
        Short aktywny,

        @Size(max = 10000)
        String uwagi

) {}
