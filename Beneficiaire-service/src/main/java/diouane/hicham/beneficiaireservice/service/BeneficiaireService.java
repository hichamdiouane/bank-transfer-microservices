package diouane.hicham.beneficiaireservice.service;

import diouane.hicham.beneficiaireservice.dto.BeneficiaireDTO;
import java.util.List;

public interface BeneficiaireService {
    List<BeneficiaireDTO> findAll();
    BeneficiaireDTO findById(Long id);
    BeneficiaireDTO create(BeneficiaireDTO dto);
    BeneficiaireDTO update(Long id, BeneficiaireDTO dto);
    void delete(Long id);
}
