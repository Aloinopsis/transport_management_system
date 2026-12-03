package tms.model.tables;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "OSOBY_KONTAKTOWE")
public class OsobaKontaktowa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "FK_KNT")
    private Long fkKnt;

    @Column(name = "IMIE")
    private String imie;

    @Column(name = "NAZWISKO")
    private String nazwisko;

    @Column(name = "STANOWISKO")
    private String stanowisko;

    @Column(name = "DZIAL")
    private String dzial;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "TELEFON")
    private String telefon;

    @Column(name = "TELEFON_DODATKOWY")
    private String telefon_dodatkowy;

    @Column(name = "AKTYWNY")
    private String aktywny;

    @Column(name = "UWAGI", columnDefinition = "TEXT")
    private String uwagi;

    @CreationTimestamp
    @Column(name = "DATA_DODANIA", updatable = false)
    private LocalDateTime dataDodania;

    @Column(name = "DATA_OSTATNIEJ_MODYFIKACJI")
    private LocalDateTime dataOstatniejModyfikacji;

}
