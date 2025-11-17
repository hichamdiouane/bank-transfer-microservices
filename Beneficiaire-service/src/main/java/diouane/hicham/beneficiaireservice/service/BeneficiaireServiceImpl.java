package diouane.hicham.beneficiaireservice.service;

import diouane.hicham.beneficiaireservice.dto.BeneficiaireDTO;
import diouane.hicham.beneficiaireservice.entities.Beneficiaire;
import diouane.hicham.beneficiaireservice.exceptions.ResourceNotFoundException;
import diouane.hicham.beneficiaireservice.mappers.BeneficiaireMapper;
import diouane.hicham.beneficiaireservice.reporisitory.BeneficiairesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BeneficiaireServiceImpl implements BeneficiaireService {

    private final BeneficiairesRepository repository;
    private final BeneficiaireMapper mapper;

    @Override
    public List<BeneficiaireDTO> findAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public BeneficiaireDTO findById(Long id) {
        Beneficiaire b = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Beneficiaire not found: " + id));
        return mapper.toDto(b);
    }

    @Override
    public BeneficiaireDTO create(BeneficiaireDTO dto) {
        Beneficiaire entity = mapper.toEntity(dto);
        entity.setId(null);
        Beneficiaire saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public BeneficiaireDTO update(Long id, BeneficiaireDTO dto) {
        Beneficiaire existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Beneficiaire not found: " + id));
        mapper.updateEntityFromDto(dto, existing);
        Beneficiaire saved = repository.save(existing);
        return mapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Beneficiaire not found: " + id);
        repository.deleteById(id);
    }
}
