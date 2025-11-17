package diouane.hicham.virementservice;

import diouane.hicham.virementservice.entities.Virement;
import diouane.hicham.virementservice.enums.TypeVirement;
import diouane.hicham.virementservice.repository.VirementRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@SpringBootApplication
@EnableFeignClients
public class VirementServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VirementServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(VirementRepository virementRepository) {
        return args -> {
            createTestVirement(virementRepository);
        };
    }

    private void createTestVirement(VirementRepository virementRepository) {
        Virement virementTest = Virement.builder()
                .beneficiaireId(1L)
                .ribSource("FR7630001007941234567890185")
                .montant(new BigDecimal("300.00"))
                .description("Virement test")
                .dateVirement(LocalDateTime.now())
                .type(TypeVirement.NORMAL)
                .build();
        virementRepository.save(virementTest);
        System.out.println("Virement test créé");
    }
}
