package tms.model.tables;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "TYPY_KONTRAHENTOW")
@Getter
@Setter
public class TypKontrahenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(nullable = false, unique = true, length = 50)
    private String kod;

    @Column(nullable = false, unique = true, length = 100)
    private String nazwa;

    @Column(nullable = false)
    private short aktywny;
}
