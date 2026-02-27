package tp3.spring3.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import tp3.spring3.model.Species;

public interface SpeciesRepository extends JpaRepository<Species, Integer> {
}