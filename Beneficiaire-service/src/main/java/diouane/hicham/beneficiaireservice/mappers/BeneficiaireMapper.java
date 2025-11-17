package diouane.hicham.beneficiaireservice.mappers;

import org.springframework.stereotype.Component;
import diouane.hicham.beneficiaireservice.entities.Beneficiaire;
import diouane.hicham.beneficiaireservice.dto.BeneficiaireDTO;

@Component
public class BeneficiaireMapper {

    public BeneficiaireDTO toDto(Beneficiaire entity) {
        if (entity == null) return null;
        return BeneficiaireDTO.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .rib(entity.getRib())
                .type(entity.getType())
                .build();
    }

    public Beneficiaire toEntity(BeneficiaireDTO dto) {
        if (dto == null) return null;
        return Beneficiaire.builder()
                .id(dto.getId())
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .rib(dto.getRib())
                .type(dto.getType())
                .build();
    }

    public void updateEntityFromDto(BeneficiaireDTO dto, Beneficiaire entity) {
        if (dto == null || entity == null) return;
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setRib(dto.getRib());
        entity.setType(dto.getType());
    }
}
