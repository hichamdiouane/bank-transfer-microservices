package diouane.hicham.virementservice.feign;

import diouane.hicham.virementservice.dto.BeneficiaireDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "Beneficiaire-service")
public interface BeneficiaireRestClient {
        @GetMapping("/beneficiaires/{id}")
        BeneficiaireDTO getBeneficiaireById(@PathVariable Long id);
}
