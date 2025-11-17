package diouane.hicham.beneficiaireservice.entities;

import diouane.hicham.beneficiaireservice.enums.TypeBeneficiaire;
import lombok.*;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Beneficiaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String rib;
    @Enumerated(EnumType.STRING)
    private TypeBeneficiaire type;
}
