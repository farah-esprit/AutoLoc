package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.MaintenanceDto;
import tn.esprit.autoloc.entity.Maintenance;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

@Service
public class MaintenanceService extends BaseService<Maintenance, MaintenanceDto> {

    private final VehiculeRepository vehiculeRepository;

    public MaintenanceService(MaintenanceRepository repository, VehiculeRepository vehiculeRepository) {
        super(repository, "Maintenance");
        this.vehiculeRepository = vehiculeRepository;
    }

    @Override
    protected Maintenance newEntity() {
        return new Maintenance();
    }

    @Override
    protected void fill(Maintenance m, MaintenanceDto d) {
        if (d.getDateFin() != null && d.getDateFin().isBefore(d.getDateDebut())) {
            throw new IllegalArgumentException("dateFin doit etre posterieure ou egale a dateDebut");
        }
        m.setDateDebut(d.getDateDebut());
        m.setDateFin(d.getDateFin());
        m.setDescription(d.getDescription());
        m.setVehicule(getOrThrow(vehiculeRepository, d.getVehiculeId(), "Vehicule"));
    }

    @Override
    protected MaintenanceDto toDto(Maintenance m) {
        return new MaintenanceDto(m.getIdMaintenance(), m.getDateDebut(), m.getDateFin(),
                m.getDescription(), m.getVehicule().getIdVehicule());
    }
}
