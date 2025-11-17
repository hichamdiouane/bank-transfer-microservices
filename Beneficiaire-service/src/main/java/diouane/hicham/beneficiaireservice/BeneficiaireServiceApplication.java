package diouane.hicham.beneficiaireservice;

import diouane.hicham.beneficiaireservice.entities.Beneficiaire;
import diouane.hicham.beneficiaireservice.enums.TypeBeneficiaire;
import diouane.hicham.beneficiaireservice.reporisitory.BeneficiairesRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BeneficiaireServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeneficiaireServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BeneficiairesRepository beneficiaireRepository) {
        return args -> {
            // Création de bénéficiaires de type Physique
            beneficiaireRepository.save(Beneficiaire.builder()
                    .prenom("Hicham").nom("Diouane")
                    .rib("FR7630001007941234567890185")
                    .type(TypeBeneficiaire.PHYSIQUE)
                    .build());

            beneficiaireRepository.save(Beneficiaire.builder()
                    .prenom("Ahmed").nom("Ahmed")
                    .rib("FR7630004000031234567890186")
                    .type(TypeBeneficiaire.PHYSIQUE)
                    .build());

            beneficiaireRepository.save(Beneficiaire.builder()
                    .prenom("Marie").nom("Dubois")
                    .rib("FR7630006000011234567890187")
                    .type(TypeBeneficiaire.PHYSIQUE)
                    .build());

            // Création de bénéficiaires de type Morale
            beneficiaireRepository.save(Beneficiaire.builder()
                    .prenom("").nom("Société ABC SARL")
                    .rib("FR7630003000011234567890188")
                    .type(TypeBeneficiaire.MORALE)
                    .build());

            beneficiaireRepository.save(Beneficiaire.builder()
                    .prenom("").nom("Entreprise XYZ SA")
                    .rib("FR7630002000011234567890189")
                    .type(TypeBeneficiaire.MORALE)
                    .build());

            // Affichage de tous les bénéficiaires
            beneficiaireRepository.findAll().forEach(b -> {
                System.out.println("======================");
                System.out.println("ID: " + b.getId());
                System.out.println("Nom: " + b.getNom());
                System.out.println("Prénom: " + b.getPrenom());
                System.out.println("RIB: " + b.getRib());
                System.out.println("Type: " + b.getType());
                System.out.println("======================");
            });
        };
    }
}
