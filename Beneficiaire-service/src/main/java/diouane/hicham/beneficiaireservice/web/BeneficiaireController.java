package diouane.hicham.beneficiaireservice.web;

import diouane.hicham.beneficiaireservice.dto.BeneficiaireDTO;
import diouane.hicham.beneficiaireservice.exceptions.ResourceNotFoundException;
import diouane.hicham.beneficiaireservice.service.BeneficiaireService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beneficiaires")
@RequiredArgsConstructor
public class BeneficiaireController {

    private final BeneficiaireService service;

    @GetMapping
    public List<BeneficiaireDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaireDTO> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.findById(id));
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<BeneficiaireDTO> create(@RequestBody BeneficiaireDTO dto) {
        BeneficiaireDTO created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BeneficiaireDTO> update(@PathVariable Long id, @RequestBody BeneficiaireDTO dto) {
        try {
            return ResponseEntity.ok(service.update(id, dto));
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
