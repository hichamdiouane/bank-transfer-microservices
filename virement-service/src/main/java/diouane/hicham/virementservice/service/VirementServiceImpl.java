package diouane.hicham.virementservice.service;

import diouane.hicham.virementservice.dto.VirementDTO;
import diouane.hicham.virementservice.exceptions.NotFoundException;
import diouane.hicham.virementservice.feign.BeneficiaireRestClient;
import diouane.hicham.virementservice.mappers.VirementMapper;
import diouane.hicham.virementservice.repository.VirementRepository;
import diouane.hicham.virementservice.entities.Virement;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VirementServiceImpl implements VirementService {

    private final VirementRepository repository;
    private final VirementMapper mapper;
    private final BeneficiaireRestClient beneficiaireRestClient;

    public VirementServiceImpl(VirementRepository repository, VirementMapper mapper, BeneficiaireRestClient beneficiaireRestClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.beneficiaireRestClient = beneficiaireRestClient;
    }

    @Override
    public VirementDTO getVirement(Long id) {
        Virement v = repository.findById(id).orElseThrow(() -> new NotFoundException("Virement not found with id: " + id));
        // fetch beneficiaire
        try{
            v.setBeneficiaire(beneficiaireRestClient.getBeneficiaireById(v.getBeneficiaireId()));
        }catch(Exception ignored){ }
        return mapper.toDto(v);
    }

    @Override
    public List<VirementDTO> listVirements() {
        return repository.findAll().stream().peek(v -> {
            try {
                v.setBeneficiaire(beneficiaireRestClient.getBeneficiaireById(v.getBeneficiaireId()));
            } catch (Exception ignored) {
            }
        }).map(mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public VirementDTO createVirement(VirementDTO dto) {
        Virement v = mapper.toEntity(dto);
        Virement saved = repository.save(v);
        try{ saved.setBeneficiaire(beneficiaireRestClient.getBeneficiaireById(saved.getBeneficiaireId())); }catch(Exception ignored){ }
        return mapper.toDto(saved);
    }

    @Override
    public VirementDTO updateVirement(Long id, VirementDTO dto) {
        Virement existing = repository.findById(id).orElseThrow(() -> new NotFoundException("Virement not found with id: " + id));
        // update fields
        existing.setBeneficiaireId(dto.getBeneficiaireId());
        existing.setRibSource(dto.getRibSource());
        existing.setMontant(dto.getMontant());
        existing.setDescription(dto.getDescription());
        existing.setDateVirement(dto.getDateVirement());
        existing.setType(dto.getType());
        Virement saved = repository.save(existing);
        try{ saved.setBeneficiaire(beneficiaireRestClient.getBeneficiaireById(saved.getBeneficiaireId())); }catch(Exception ignored){ }
        return mapper.toDto(saved);
    }

    @Override
    public void deleteVirement(Long id) {
        if(!repository.existsById(id)) throw new NotFoundException("Virement not found with id: " + id);
        repository.deleteById(id);
    }
}
