package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ScheduleDTO createSchedule(
            @RequestBody ScheduleDTO scheduleDTO) {

        Schedule schedule = new Schedule();

        schedule.setDate(scheduleDTO.getDate());
        schedule.setActivities(scheduleDTO.getActivities());

        Schedule savedSchedule =
                scheduleService.createSchedule(
                        schedule,
                        scheduleDTO.getEmployeeIds(),
                        scheduleDTO.getPetIds()
                );

        return convertScheduleToDTO(savedSchedule);
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {

        return scheduleService.getAllSchedules()
                .stream()
                .map(this::convertScheduleToDTO)
                .toList();
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(
            @PathVariable long petId) {

        return scheduleService.getScheduleForPet(petId)
                .stream()
                .map(this::convertScheduleToDTO)
                .toList();
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(
            @PathVariable long employeeId) {

        return scheduleService.getScheduleForEmployee(employeeId)
                .stream()
                .map(this::convertScheduleToDTO)
                .toList();
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(
            @PathVariable long customerId) {

        return scheduleService.getScheduleForCustomer(customerId)
                .stream()
                .map(this::convertScheduleToDTO)
                .toList();
    }

    private ScheduleDTO convertScheduleToDTO(
            Schedule schedule) {

        ScheduleDTO scheduleDTO = new ScheduleDTO();

        scheduleDTO.setId(schedule.getId());
        scheduleDTO.setDate(schedule.getDate());
        scheduleDTO.setActivities(
                schedule.getActivities());

        scheduleDTO.setEmployeeIds(
                schedule.getEmployees()
                        .stream()
                        .map(employee -> employee.getId())
                        .toList()
        );

        scheduleDTO.setPetIds(
                schedule.getPets()
                        .stream()
                        .map(pet -> pet.getId())
                        .toList()
        );

        return scheduleDTO;
    }
}