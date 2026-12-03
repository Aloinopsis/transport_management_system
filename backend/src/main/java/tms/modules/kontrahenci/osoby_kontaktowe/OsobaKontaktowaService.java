package tms.modules.kontrahenci.osoby_kontaktowe;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.modules.kontrahenci.osoby_kontaktowe.dto.OsobaKontaktowaResponse;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OsobaKontaktowaService {

    private final OsobaKontaktowaRepository repository;
    private final OsobaKontaktowaMapper mapper;

    public List<OsobaKontaktowaResponse> findAll(Long fkKnt) {
        return repository.findAllByFkKnt(fkKnt).stream().map(mapper::toResponse).toList();
    }
}
