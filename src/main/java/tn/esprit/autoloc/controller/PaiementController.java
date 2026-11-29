package tn.esprit.autoloc.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.PaiementDto;
import tn.esprit.autoloc.service.PaiementService;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    private final PaiementService service;

    public PaiementController(PaiementService service) { this.service = service; }

    @GetMapping
    public List<PaiementDto> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public PaiementDto getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaiementDto create(@Valid @RequestBody PaiementDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public PaiementDto update(@PathVariable Long id, @Valid @RequestBody PaiementDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
