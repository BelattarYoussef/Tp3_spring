package tp3.spring3;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import tp3.spring3.model.Animal;
import tp3.spring3.model.Species;
import tp3.spring3.repository.AnimalRepository;
import tp3.spring3.repository.SpeciesRepository;

@SpringBootApplication
public class Spring3Application implements CommandLineRunner {

	@Autowired
	private AnimalRepository animalRepository;

	@Autowired
	private SpeciesRepository speciesRepository;

	public static void main(String[] args) {
		SpringApplication.run(Spring3Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		System.out.println("Liste des animaux");
		animalRepository.findAll().forEach(System.out::println);

		System.out.println("\nListe des espèces");
		speciesRepository.findAll().forEach(System.out::println);

		System.out.println("\nCréation d'un animal");
		Species chien = speciesRepository.findById(1).orElse(null);

		Animal nouvelAnimal = new Animal();
		nouvelAnimal.setName("Buddy");
		nouvelAnimal.setAge(2);
		nouvelAnimal.setSpecies(chien);

		animalRepository.save(nouvelAnimal);
		System.out.println("Animal créé : " + nouvelAnimal);

		System.out.println("\nRecherche par ID");
		Animal found = animalRepository.findById(1).orElse(null);
		System.out.println("Animal trouvé : " + found);

		System.out.println("\nSuppression");
		System.out.println("Nombre d'animaux avant : " + animalRepository.findAll().size());
		animalRepository.delete(nouvelAnimal);
		System.out.println("Nombre d'animaux après : " + animalRepository.findAll().size());
	}
}
