package tms.modules.kontrahenci.osoby_kontaktowe;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tms.model.tables.OsobaKontaktowa;

@Repository
public interface OsobaKontaktowaRepository extends JpaRepository<OsobaKontaktowa, Long> {

}
