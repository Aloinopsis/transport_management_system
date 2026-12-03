package tms.modules.kontrahenci.osoby_kontaktowe.dto;

import java.time.LocalDateTime;

public record OsobaKontaktowaResponse(
    Long id,
    Long fkKnt,
    String imie,
    String nazwisko,
    String stanowisko,
    String dzial,
    String email,
    String telefon,
    String telefonDodatkowy,
    Short aktywny,
    String uwagi,
    LocalDateTime dataDodania,
    LocalDateTime dataOstatniejModyfikacji
    ) {}
