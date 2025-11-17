package diouane.hicham.virementservice.entities;

import diouane.hicham.virementservice.enums.TypeVirement;
import diouane.hicham.virementservice.dto.BeneficiaireDTO;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Virement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long beneficiaireId;
    private String ribSource;
    private BigDecimal montant;
    private String description;
    private LocalDateTime dateVirement;
    @Enumerated(EnumType.STRING)
    private TypeVirement type;
    @Transient private BeneficiaireDTO beneficiaire;
}