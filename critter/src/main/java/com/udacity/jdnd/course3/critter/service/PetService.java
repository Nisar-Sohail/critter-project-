package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {

    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public PetService(PetRepository petRepository,
                      CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }
    public Pet savePet(Pet pet, Long ownerId) {

        Customer owner = customerRepository
                .findById(ownerId)
                .orElseThrow();

        pet.setOwner(owner);

        Pet savedPet = petRepository.save(pet);

        if (owner.getPets() == null) {
            owner.setPets(new java.util.ArrayList<>());
        }

        owner.getPets().add(savedPet);

        customerRepository.save(owner);

        return savedPet;
    }

    public Pet getPet(Long petId) {
        return petRepository.findById(petId).orElse(null);
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public List<Pet> getPetsByOwner(Long ownerId) {
        return petRepository.findByOwnerId(ownerId);
    }
}