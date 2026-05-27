package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final PetRepository petRepository;

    public ScheduleService(
            ScheduleRepository scheduleRepository,
            EmployeeRepository employeeRepository,
            PetRepository petRepository) {

        this.scheduleRepository = scheduleRepository;
        this.employeeRepository = employeeRepository;
        this.petRepository = petRepository;
    }

    public Schedule createSchedule(
            Schedule schedule,
            List<Long> employeeIds,
            List<Long> petIds) {

        List<Employee> assignedEmployees =
                loadEmployees(employeeIds);

        List<Pet> assignedPets =
                loadPets(petIds);

        schedule.setEmployees(assignedEmployees);
        schedule.setPets(assignedPets);

        return scheduleRepository.save(schedule);
    }

    public List<Schedule> getAllSchedules() {

        return scheduleRepository.findAll();
    }

    public List<Schedule> getScheduleForPet(
            Long petId) {

        return scheduleRepository.findByPetsId(petId);
    }

    public List<Schedule> getScheduleForEmployee(
            Long employeeId) {

        return scheduleRepository.findByEmployeesId(employeeId);
    }

    public List<Schedule> getScheduleForCustomer(
            Long customerId) {

        List<Pet> customerPets =
                petRepository.findByOwnerId(customerId);

        List<Schedule> customerSchedules =
                new ArrayList<>();

        for (Pet pet : customerPets) {

            List<Schedule> schedules =
                    scheduleRepository.findByPetsId(
                            pet.getId());

            for (Schedule schedule : schedules) {

                if (!customerSchedules.contains(schedule)) {
                    customerSchedules.add(schedule);
                }
            }
        }

        return customerSchedules;
    }

    private List<Employee> loadEmployees(
            List<Long> employeeIds) {

        return employeeRepository
                .findAllById(employeeIds);
    }

    private List<Pet> loadPets(
            List<Long> petIds) {

        return petRepository.findAllById(petIds);
    }
}