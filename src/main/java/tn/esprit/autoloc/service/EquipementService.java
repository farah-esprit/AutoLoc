package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.EquipementDto;
import tn.esprit.autoloc.entity.Equipement;
import tn.esprit.autoloc.repository.EquipementRepository;

@Service
public class EquipementService extends BaseService<Equipement, EquipementDto> {

    public EquipementService(EquipementRepository repository) {
        super(repository, "Equipement");
    }

    @Override
    protected Equipement newEntity() {
        return new Equipement();
    }

    @Override
    protected void fill(Equipement e, EquipementDto d) {
        e.setLibelle(d.getLibelle());
    }

    @Override
    protected EquipementDto toDto(Equipement e) {
        return new EquipementDto(e.getIdEquipement(), e.getLibelle());
    }
}
