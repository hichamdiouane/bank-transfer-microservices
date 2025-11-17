package diouane.hicham.virementservice.mappers;

import diouane.hicham.virementservice.dto.VirementDTO;
import diouane.hicham.virementservice.entities.Virement;
import org.springframework.stereotype.Component;

@Component
public class VirementMapper {


    public VirementDTO toDto(Virement v){
        if(v==null) return null;
        return VirementDTO.builder()
                .id(v.getId())
                .beneficiaireId(v.getBeneficiaireId())
                .ribSource(v.getRibSource())
                .montant(v.getMontant())
                .description(v.getDescription())
                .dateVirement(v.getDateVirement())
                .type(v.getType())
                .beneficiaire(v.getBeneficiaire())
                .build();
    }

    public Virement toEntity(VirementDTO d){
        if(d==null) return null;
        Virement v = Virement.builder()
                .id(d.getId())
                .beneficiaireId(d.getBeneficiaireId())
                .ribSource(d.getRibSource())
                .montant(d.getMontant())
                .description(d.getDescription())
                .dateVirement(d.getDateVirement())
                .type(d.getType())
                .build();
        return v;
    }
}
