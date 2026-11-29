package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.autoloc.enums.ModePaiement;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDto {

    private Long idPaiement;

    @NotNull(message = "Le montant est obligatoire")
    @Positive(message = "Le montant doit etre positif")
    private BigDecimal montant;

    @NotNull(message = "datePaiement est obligatoire")
    private LocalDate datePaiement;

    @NotNull(message = "modePaiement est obligatoire (CARTE, ESPECES, VIREMENT)")
    private ModePaiement modePaiement;

    @NotNull(message = "contratId est obligatoire")
    private Long contratId;
}
