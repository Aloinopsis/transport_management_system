package tms.modules.kontrahenci.osoby_kontaktowe;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tms.model.tables.OsobaKontaktowa;

import java.util.List;

@Repository
public interface OsobaKontaktowaRepository extends JpaRepository<OsobaKontaktowa, Long> {
    List<OsobaKontaktowa> findAllByFkKnt(Long fkKnt);
}
