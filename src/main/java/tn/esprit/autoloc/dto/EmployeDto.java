package tn.esprit.autoloc.dto;

import lombok.*;
import tn.esprit.autoloc.enums.RoleEmploye;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDto {

    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private Long agenceId;
}
