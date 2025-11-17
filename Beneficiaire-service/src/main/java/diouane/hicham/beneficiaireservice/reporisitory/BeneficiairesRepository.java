package diouane.hicham.beneficiaireservice.reporisitory;

import diouane.hicham.beneficiaireservice.entities.Beneficiaire;
import org.springframework.data.jpa.repository.JpaRepository;

//@RepositoryRestResource
public interface BeneficiairesRepository extends JpaRepository<Beneficiaire, Long> {
}