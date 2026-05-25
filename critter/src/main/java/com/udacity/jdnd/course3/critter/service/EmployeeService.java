package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee getEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId).orElse(null);
    }

    public void setAvailability(Set<DayOfWeek> daysAvailable,
                                Long employeeId) {

        Employee employee = getEmployee(employeeId);

        if (employee != null) {
            employee.setDaysAvailable(daysAvailable);
            employeeRepository.save(employee);
        }
    }

    public List<Employee> findEmployeesForService(DayOfWeek day,
                                                  Set<EmployeeSkill> skills) {

        return employeeRepository.findAll()
                .stream()
                .filter(employee ->
                        employee.getDaysAvailable() != null &&
                                employee.getDaysAvailable().contains(day))
                .filter(employee ->
                        employee.getSkills() != null &&
                                employee.getSkills().containsAll(skills))
                .collect(Collectors.toList());
    }
}


