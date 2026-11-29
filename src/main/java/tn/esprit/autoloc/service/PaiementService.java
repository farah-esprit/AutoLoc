package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.PaiementDto;
import tn.esprit.autoloc.entity.Paiement;
import tn.esprit.autoloc.repository.PaiementRepository;
import tn.esprit.autoloc.repository.ContratRepository;

@Service
public class PaiementService extends BaseService<Paiement, PaiementDto> {

    private final ContratRepository contratRepository;

    public PaiementService(PaiementRepository repository, ContratRepository contratRepository) {
        super(repository, "Paiement");
        this.contratRepository = contratRepository;
    }

    @Override
    protected Paiement newEntity() {
        return new Paiement();
    }

    @Override
    protected void fill(Paiement p, PaiementDto d) {
        p.setMontant(d.getMontant());
        p.setDatePaiement(d.getDatePaiement());
        p.setModePaiement(d.getModePaiement());
        p.setContrat(getOrThrow(contratRepository, d.getContratId(), "Contrat"));
    }

    @Override
    protected PaiementDto toDto(Paiement p) {
        return new PaiementDto(p.getIdPaiement(), p.getMontant(), p.getDatePaiement(), p.getModePaiement(),
                p.getContrat().getIdContrat());
    }
}
