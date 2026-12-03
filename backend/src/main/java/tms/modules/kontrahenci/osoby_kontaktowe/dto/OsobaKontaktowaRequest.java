package tms.modules.kontrahenci.osoby_kontaktowe.dto;

import jakarta.validation.constraints.*;

public record OsobaKontaktowaRequest(

        @NotBlank
        @Size(max = 255)
        String imie,

        @Size(max = 255)
        String nazwisko,

        @Size(max = 255)
        String stanowisko,

        @Size(max = 255)
        String dzial,

        @Email
        @Size(max = 255)
        String email,

        @Size(max = 255)
        String telefon,

        @Size(max = 255)
        String telefonDodatkowy,

        @NotNull
        @Min(0)
        @Max(1)
        Short aktywny,

        @Size(max = 255)
        String uwagi

) {}
