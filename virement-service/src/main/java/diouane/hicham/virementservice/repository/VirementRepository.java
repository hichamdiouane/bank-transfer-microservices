package diouane.hicham.virementservice.repository;

import diouane.hicham.virementservice.entities.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepository extends JpaRepository<Virement, Long> {

}
