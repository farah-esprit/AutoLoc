package tn.esprit.autoloc.controller;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.EquipementDto;
import tn.esprit.autoloc.service.EquipementService;

@RestController
@RequestMapping("/api/equipements")
public class EquipementController {

    private final EquipementService service;

    public EquipementController(EquipementService service) { this.service = service; }

    @GetMapping
    public List<EquipementDto> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public EquipementDto getById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDto create(@Valid @RequestBody EquipementDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public EquipementDto update(@PathVariable Long id, @Valid @RequestBody EquipementDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
