package diouane.hicham.virementservice.dto;

import diouane.hicham.virementservice.enums.TypeVirement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VirementDTO {
    private Long id;
    private Long beneficiaireId;
    private String ribSource;
    private BigDecimal montant;
    private String description;
    private LocalDateTime dateVirement;
    private TypeVirement type;
    private BeneficiaireDTO beneficiaire;
}
