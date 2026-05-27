package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.service.PetService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/pet")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO requestPet) {

        Pet petToSave = buildPetEntity(requestPet);

        Pet storedPet =
                petService.savePet(petToSave, requestPet.getOwnerId());

        return buildPetDTO(storedPet);
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {

        Pet foundPet = petService.getPet(petId);

        return buildPetDTO(foundPet);
    }

    @GetMapping
    public List<PetDTO> getPets() {

        List<Pet> allPets = petService.getAllPets();
        List<PetDTO> petResponses = new ArrayList<>();

        for (Pet pet : allPets) {
            petResponses.add(buildPetDTO(pet));
        }

        return petResponses;
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {

        List<Pet> ownerPets =
                petService.getPetsByOwner(ownerId);

        List<PetDTO> petDTOList = new ArrayList<>();

        for (Pet pet : ownerPets) {
            petDTOList.add(buildPetDTO(pet));
        }

        return petDTOList;
    }

    private Pet buildPetEntity(PetDTO petDTO) {

        Pet pet = new Pet();

        pet.setName(petDTO.getName());
        pet.setType(petDTO.getType());
        pet.setBirthDate(petDTO.getBirthDate());
        pet.setNotes(petDTO.getNotes());

        return pet;
    }

    private PetDTO buildPetDTO(Pet pet) {

        PetDTO dto = new PetDTO();

        dto.setId(pet.getId());
        dto.setName(pet.getName());
        dto.setType(pet.getType());
        dto.setBirthDate(pet.getBirthDate());
        dto.setNotes(pet.getNotes());

        if (pet.getOwner() != null) {
            dto.setOwnerId(pet.getOwner().getId());
        }

        return dto;
    }
}