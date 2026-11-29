package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDto {

    private Long idMaintenance;

    @NotNull(message = "dateDebut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;
    private String description;

    @NotNull(message = "vehiculeId est obligatoire")
    private Long vehiculeId;
}
