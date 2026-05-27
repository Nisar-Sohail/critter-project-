package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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

        Customer petOwner = findCustomer(ownerId);

        attachOwnerToPet(pet, petOwner);

        Pet storedPet = petRepository.save(pet);

        updateCustomerPets(petOwner, storedPet);

        return storedPet;
    }

    public Pet getPet(Long petId) {

        return petRepository
                .findById(petId)
                .orElse(null);
    }

    public List<Pet> getAllPets() {

        return petRepository.findAll();
    }

    public List<Pet> getPetsByOwner(Long ownerId) {

        return petRepository.findByOwnerId(ownerId);
    }

    private Customer findCustomer(Long ownerId) {

        return customerRepository
                .findById(ownerId)
                .orElseThrow();
    }

    private void attachOwnerToPet(
            Pet pet,
            Customer owner) {

        pet.setOwner(owner);
    }

    private void updateCustomerPets(
            Customer owner,
            Pet pet) {

        if (owner.getPets() == null) {
            owner.setPets(new ArrayList<>());
        }

        owner.getPets().add(pet);

        customerRepository.save(owner);
    }
}