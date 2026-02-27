package tp3.spring3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tp3.spring3.model.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {
}