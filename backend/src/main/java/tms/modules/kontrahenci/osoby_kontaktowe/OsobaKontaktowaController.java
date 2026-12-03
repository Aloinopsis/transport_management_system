package tms.modules.kontrahenci.osoby_kontaktowe;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import tms.modules.kontrahenci.osoby_kontaktowe.dto.OsobaKontaktowaResponse;

import java.util.List;

@Controller
@RequestMapping("/api/kontrahenci/{kontrahentId}/osoby-kontaktowe")
@RequiredArgsConstructor
public class OsobaKontaktowaController {

    private final OsobaKontaktowaService service;

    @GetMapping
    public ResponseEntity<List<OsobaKontaktowaResponse>> findAll(@PathVariable("kontrahentId") Long fkKnt) {
        return ResponseEntity.ok(service.findAll(fkKnt));
    }

}
