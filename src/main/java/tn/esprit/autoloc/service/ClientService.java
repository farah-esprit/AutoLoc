package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.ClientDto;
import tn.esprit.autoloc.entity.Client;
import tn.esprit.autoloc.repository.ClientRepository;
import java.time.LocalDate;

@Service
public class ClientService extends BaseService<Client, ClientDto> {

    public ClientService(ClientRepository repository) {
        super(repository, "Client");
    }

    @Override
    protected Client newEntity() {
        return new Client();
    }

    @Override
    protected void fill(Client c, ClientDto d) {
        c.setNom(d.getNom());
        c.setPrenom(d.getPrenom());
        c.setEmail(d.getEmail());
        c.setTelephone(d.getTelephone());
        c.setNumPermis(d.getNumPermis());
        c.setDateInscription(d.getDateInscription() != null ? d.getDateInscription() : LocalDate.now());
    }

    @Override
    protected ClientDto toDto(Client c) {
        return new ClientDto(c.getIdClient(), c.getNom(), c.getPrenom(), c.getEmail(),
                c.getTelephone(), c.getNumPermis(), c.getDateInscription());
    }
}
