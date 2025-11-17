package diouane.hicham.virementservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaireDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String rib;
    private String type;
}
