package diouane.hicham.virementservice.web;

import diouane.hicham.virementservice.dto.VirementDTO;
import diouane.hicham.virementservice.service.VirementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/virements")
public class VirementController {

    private final VirementService service;

    public VirementController(VirementService service) {
        this.service = service;
    }

    @GetMapping
    public List<VirementDTO> list(){
        return service.listVirements();
    }

    @GetMapping("/{id}")
    public VirementDTO get(@PathVariable Long id){
        return service.getVirement(id);
    }

    @PostMapping
    public ResponseEntity<VirementDTO> create(@RequestBody VirementDTO dto){
        VirementDTO created = service.createVirement(dto);
        return ResponseEntity.created(URI.create("virements/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public VirementDTO update(@PathVariable Long id, @RequestBody VirementDTO dto){
        return service.updateVirement(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.deleteVirement(id);
        return ResponseEntity.noContent().build();
    }
}
