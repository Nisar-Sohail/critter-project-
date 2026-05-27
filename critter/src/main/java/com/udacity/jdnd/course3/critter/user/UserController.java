package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.service.CustomerService;
import com.udacity.jdnd.course3.critter.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/user")
public class UserController {

    private final CustomerService customerService;
    private final EmployeeService employeeService;

    public UserController(CustomerService customerService,
                          EmployeeService employeeService) {
        this.customerService = customerService;
        this.employeeService = employeeService;
    }

    @PostMapping("/customer")
    public CustomerDTO saveCustomer(
            @RequestBody CustomerDTO requestData) {

        Customer customerToSave =
                createCustomerEntity(requestData);

        Customer persistedCustomer =
                customerService.saveCustomer(customerToSave);

        return buildCustomerResponse(persistedCustomer);
    }

    @GetMapping("/customer")
    public List<CustomerDTO> getAllCustomers() {

        List<Customer> customerList =
                customerService.getAllCustomers();

        List<CustomerDTO> response =
                new ArrayList<>();

        for (Customer customer : customerList) {
            response.add(buildCustomerResponse(customer));
        }

        return response;
    }

    @GetMapping("/customer/pet/{petId}")
    public CustomerDTO getOwnerByPet(
            @PathVariable long petId) {

        Customer owner =
                customerService.getOwnerByPet(petId);

        return buildCustomerResponse(owner);
    }

    @PostMapping("/employee")
    public EmployeeDTO saveEmployee(
            @RequestBody EmployeeDTO requestData) {

        Employee employeeToSave =
                createEmployeeEntity(requestData);

        Employee storedEmployee =
                employeeService.saveEmployee(employeeToSave);

        return buildEmployeeResponse(storedEmployee);
    }

    @GetMapping("/employee/{employeeId}")
    public EmployeeDTO getEmployee(
            @PathVariable long employeeId) {

        Employee employee =
                employeeService.getEmployee(employeeId);

        return buildEmployeeResponse(employee);
    }

    @PutMapping("/employee/{employeeId}")
    public void setAvailability(
            @RequestBody Set<DayOfWeek> availableDays,
            @PathVariable long employeeId) {

        employeeService.setAvailability(
                availableDays,
                employeeId
        );
    }

    @PostMapping("/employee/availability")
    public List<EmployeeDTO> findEmployeesForService(
            @RequestBody EmployeeRequestDTO requestData) {

        List<Employee> matchedEmployees =
                employeeService.findEmployeesForService(
                        requestData.getDate().getDayOfWeek(),
                        requestData.getSkills()
                );

        List<EmployeeDTO> employeeResponses =
                new ArrayList<>();

        for (Employee employee : matchedEmployees) {
            employeeResponses.add(
                    buildEmployeeResponse(employee)
            );
        }

        return employeeResponses;
    }

    private Customer createCustomerEntity(
            CustomerDTO customerData) {

        Customer customer = new Customer();

        customer.setName(customerData.getName());
        customer.setPhoneNumber(
                customerData.getPhoneNumber());
        customer.setNotes(customerData.getNotes());

        return customer;
    }

    private Employee createEmployeeEntity(
            EmployeeDTO employeeData) {

        Employee employee = new Employee();

        employee.setName(employeeData.getName());
        employee.setSkills(employeeData.getSkills());
        employee.setDaysAvailable(
                employeeData.getDaysAvailable());

        return employee;
    }

    private CustomerDTO buildCustomerResponse(
            Customer customer) {

        CustomerDTO dto = new CustomerDTO();

        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setPhoneNumber(customer.getPhoneNumber());
        dto.setNotes(customer.getNotes());

        dto.setPetIds(extractPetIds(customer));

        return dto;
    }

    private EmployeeDTO buildEmployeeResponse(
            Employee employee) {

        EmployeeDTO dto = new EmployeeDTO();

        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setSkills(employee.getSkills());
        dto.setDaysAvailable(
                employee.getDaysAvailable());

        return dto;
    }

    private List<Long> extractPetIds(
            Customer customer) {

        List<Long> petIds =
                new ArrayList<>();

        if (customer.getPets() == null) {
            return petIds;
        }

        for (Pet pet : customer.getPets()) {
            petIds.add(pet.getId());
        }

        return petIds;
    }
}