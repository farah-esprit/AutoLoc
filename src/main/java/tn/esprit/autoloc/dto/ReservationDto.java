package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.autoloc.enums.StatutReservation;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDto {

    private Long idReservation;

    @NotNull(message = "dateDebut est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "dateFin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "Le statut est obligatoire")
    private StatutReservation statut;

    @NotNull(message = "vehiculeId est obligatoire")
    private Long vehiculeId;

    @NotNull(message = "clientId est obligatoire")
    private Long clientId;
}
