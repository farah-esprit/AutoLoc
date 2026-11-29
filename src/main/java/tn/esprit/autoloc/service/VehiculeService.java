package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.VehiculeDto;
import tn.esprit.autoloc.entity.Vehicule;
import tn.esprit.autoloc.repository.VehiculeRepository;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import tn.esprit.autoloc.entity.Equipement;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EquipementRepository;

@Service
public class VehiculeService extends BaseService<Vehicule, VehiculeDto> {

    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    public VehiculeService(VehiculeRepository repository, AgenceRepository agenceRepository,
                           EquipementRepository equipementRepository) {
        super(repository, "Vehicule");
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    @Override
    protected Vehicule newEntity() {
        return new Vehicule();
    }

    @Override
    protected void fill(Vehicule v, VehiculeDto d) {
        v.setImmatriculation(d.getImmatriculation());
        v.setMarque(d.getMarque());
        v.setModele(d.getModele());
        v.setCategorie(d.getCategorie());
        v.setTarifJournalier(d.getTarifJournalier());
        v.setStatut(d.getStatut());
        v.setAgence(getOrThrow(agenceRepository, d.getAgenceId(), "Agence"));

        Set<Equipement> equipements = new HashSet<>();
        if (d.getEquipementIds() != null) {
            for (Long id : d.getEquipementIds()) {
                equipements.add(getOrThrow(equipementRepository, id, "Equipement"));
            }
        }
        v.setEquipements(equipements);
    }

    @Override
    protected VehiculeDto toDto(Vehicule v) {
        Set<Long> equipementIds = v.getEquipements().stream()
                .map(Equipement::getIdEquipement)
                .collect(Collectors.toSet());
        return new VehiculeDto(v.getIdVehicule(), v.getImmatriculation(), v.getMarque(), v.getModele(),
                v.getCategorie(), v.getTarifJournalier(), v.getStatut(),
                v.getAgence().getIdAgence(), equipementIds);
    }
}
