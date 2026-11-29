package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.EmployeDto;
import tn.esprit.autoloc.entity.Employe;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.repository.AgenceRepository;

@Service
public class EmployeService extends BaseService<Employe, EmployeDto> {

    private final AgenceRepository agenceRepository;

    public EmployeService(EmployeRepository repository, AgenceRepository agenceRepository) {
        super(repository, "Employe");
        this.agenceRepository = agenceRepository;
    }

    @Override
    protected Employe newEntity() {
        return new Employe();
    }

    @Override
    protected void fill(Employe e, EmployeDto d) {
        e.setNom(d.getNom());
        e.setPrenom(d.getPrenom());
        e.setRole(d.getRole());
        e.setAgence(getOrThrow(agenceRepository, d.getAgenceId(), "Agence"));
    }

    @Override
    protected EmployeDto toDto(Employe e) {
        return new EmployeDto(e.getIdEmploye(), e.getNom(), e.getPrenom(), e.getRole(),
                e.getAgence().getIdAgence());
    }
}
