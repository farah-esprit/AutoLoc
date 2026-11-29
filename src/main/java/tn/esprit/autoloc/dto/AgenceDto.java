package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.NotBlank;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDto {

    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
}
