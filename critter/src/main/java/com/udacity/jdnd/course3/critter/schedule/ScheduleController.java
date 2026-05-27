package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO requestData) {

        Schedule scheduleToCreate = new Schedule();
        scheduleToCreate.setDate(requestData.getDate());
        scheduleToCreate.setActivities(requestData.getActivities());

        Schedule createdSchedule =
                scheduleService.createSchedule(
                        scheduleToCreate,
                        requestData.getEmployeeIds(),
                        requestData.getPetIds()
                );

        return buildScheduleDTO(createdSchedule);
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {

        List<Schedule> schedules =
                scheduleService.getAllSchedules();

        return convertSchedules(schedules);
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(
            @PathVariable long petId) {

        List<Schedule> petSchedules =
                scheduleService.getScheduleForPet(petId);

        return convertSchedules(petSchedules);
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(
            @PathVariable long employeeId) {

        List<Schedule> employeeSchedules =
                scheduleService.getScheduleForEmployee(employeeId);

        return convertSchedules(employeeSchedules);
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(
            @PathVariable long customerId) {

        List<Schedule> customerSchedules =
                scheduleService.getScheduleForCustomer(customerId);

        return convertSchedules(customerSchedules);
    }

    private List<ScheduleDTO> convertSchedules(
            List<Schedule> schedules) {

        List<ScheduleDTO> responseList =
                new ArrayList<>();

        for (Schedule schedule : schedules) {
            responseList.add(buildScheduleDTO(schedule));
        }

        return responseList;
    }

    private ScheduleDTO buildScheduleDTO(
            Schedule schedule) {

        ScheduleDTO dto = new ScheduleDTO();

        dto.setId(schedule.getId());
        dto.setDate(schedule.getDate());
        dto.setActivities(schedule.getActivities());

        dto.setEmployeeIds(
                extractEmployeeIds(schedule.getEmployees()));

        dto.setPetIds(
                extractPetIds(schedule.getPets()));

        return dto;
    }

    private List<Long> extractEmployeeIds(
            List<Employee> employees) {

        List<Long> employeeIds =
                new ArrayList<>();

        for (Employee employee : employees) {
            employeeIds.add(employee.getId());
        }

        return employeeIds;
    }

    private List<Long> extractPetIds(
            List<Pet> pets) {

        List<Long> petIds =
                new ArrayList<>();

        for (Pet pet : pets) {
            petIds.add(pet.getId());
        }

        return petIds;
    }
}