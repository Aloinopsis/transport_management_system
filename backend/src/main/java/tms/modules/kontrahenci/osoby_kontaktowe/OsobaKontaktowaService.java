package tms.modules.kontrahenci.osoby_kontaktowe;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.modules.kontrahenci.osoby_kontaktowe.dto.OsobaKontaktowaResponse;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OsobaKontaktowaService {

    private final OsobaKontaktowaRepository repository;
    private final OsobaKontaktowaMapper mapper;

    public Page<OsobaKontaktowaResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResponse);
    }
}
