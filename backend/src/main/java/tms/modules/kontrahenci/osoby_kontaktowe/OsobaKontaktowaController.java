package tms.modules.kontrahenci.osoby_kontaktowe;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import tms.modules.kontrahenci.osoby_kontaktowe.dto.OsobaKontaktowaResponse;

@Controller
@RequestMapping("/api/kontrahenci{id}/osoby-kontaktowe")
@RequiredArgsConstructor
public class OsobaKontaktowaController {

    private final OsobaKontaktowaService service;

    @GetMapping
    public Page<OsobaKontaktowaResponse> findAll(@PageableDefault(size = 100, sort = "id", direction = Sort.Direction.DESC)Pageable pageable) {
        return service.findAll(pageable);
    }

}
