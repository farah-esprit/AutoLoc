package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDto {

    private Long idEquipement;

    @NotBlank(message = "Le libelle est obligatoire")
    private String libelle;
}
