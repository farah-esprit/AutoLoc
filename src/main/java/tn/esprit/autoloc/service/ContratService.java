package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.ContratDto;
import tn.esprit.autoloc.entity.Contrat;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.ReservationRepository;

@Service
public class ContratService extends BaseService<Contrat, ContratDto> {

    private final ReservationRepository reservationRepository;

    public ContratService(ContratRepository repository, ReservationRepository reservationRepository) {
        super(repository, "Contrat");
        this.reservationRepository = reservationRepository;
    }

    @Override
    protected Contrat newEntity() {
        return new Contrat();
    }

    @Override
    protected void fill(Contrat c, ContratDto d) {
        c.setDateSignature(d.getDateSignature());
        c.setMontantTotal(d.getMontantTotal());
        c.setValide(d.isValide());
        c.setReservation(getOrThrow(reservationRepository, d.getReservationId(), "Reservation"));
    }

    @Override
    protected ContratDto toDto(Contrat c) {
        return new ContratDto(c.getIdContrat(), c.getDateSignature(), c.getMontantTotal(), c.isValide(),
                c.getReservation().getIdReservation());
    }
}
