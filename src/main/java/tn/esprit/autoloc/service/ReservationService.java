package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.ReservationDto;
import tn.esprit.autoloc.entity.Reservation;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

@Service
public class ReservationService extends BaseService<Reservation, ReservationDto> {

    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;

    public ReservationService(ReservationRepository repository, VehiculeRepository vehiculeRepository,
                              ClientRepository clientRepository) {
        super(repository, "Reservation");
        this.vehiculeRepository = vehiculeRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    protected Reservation newEntity() {
        return new Reservation();
    }

    @Override
    protected void fill(Reservation r, ReservationDto d) {
        if (d.getDateFin().isBefore(d.getDateDebut())) {
            throw new IllegalArgumentException("dateFin doit etre posterieure ou egale a dateDebut");
        }
        r.setDateDebut(d.getDateDebut());
        r.setDateFin(d.getDateFin());
        r.setStatut(d.getStatut());
        r.setVehicule(getOrThrow(vehiculeRepository, d.getVehiculeId(), "Vehicule"));
        r.setClient(getOrThrow(clientRepository, d.getClientId(), "Client"));
    }

    @Override
    protected ReservationDto toDto(Reservation r) {
        return new ReservationDto(r.getIdReservation(), r.getDateDebut(), r.getDateFin(), r.getStatut(),
                r.getVehicule().getIdVehicule(), r.getClient().getIdClient());
    }
}
