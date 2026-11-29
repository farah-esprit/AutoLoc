package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.AgenceDto;
import tn.esprit.autoloc.entity.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;

@Service
public class AgenceService extends BaseService<Agence, AgenceDto> {

    public AgenceService(AgenceRepository repository) {
        super(repository, "Agence");
    }

    @Override
    protected Agence newEntity() {
        return new Agence();
    }

    @Override
    protected void fill(Agence a, AgenceDto d) {
        a.setNom(d.getNom());
        a.setVille(d.getVille());
        a.setAdresse(d.getAdresse());
        a.setTelephone(d.getTelephone());
    }

    @Override
    protected AgenceDto toDto(Agence a) {
        return new AgenceDto(a.getIdAgence(), a.getNom(), a.getVille(), a.getAdresse(), a.getTelephone());
    }
}
