package diouane.hicham.virementservice.service;

import diouane.hicham.virementservice.dto.VirementDTO;

import java.util.List;

public interface VirementService {
    VirementDTO getVirement(Long id);
    List<VirementDTO> listVirements();
    VirementDTO createVirement(VirementDTO dto);
    VirementDTO updateVirement(Long id, VirementDTO dto);
    void deleteVirement(Long id);
}
