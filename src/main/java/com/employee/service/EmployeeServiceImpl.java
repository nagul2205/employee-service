package com.employee.service;

import com.employee.dto.DepartmentDto;
import com.employee.dto.EmployeeDto;
import com.employee.entity.Employee;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {


    private final EmployeeRepository repository;
    private final ModelMapper mapper;
    private final RestTemplate restTemplate;

    public EmployeeServiceImpl(EmployeeRepository repository, ModelMapper mapper, RestTemplate restTemplate) {
        this.repository = repository;
        this.mapper = mapper;
        this.restTemplate = restTemplate;
    }


    @Override
    public EmployeeDto createEmployee(EmployeeDto dto) {
// You can add checks like unique email
        Employee entity = mapper.map(dto, Employee.class);
        Employee saved = repository.save(entity);
        return mapper.map(saved, EmployeeDto.class);
    }


    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee e = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        DepartmentDto departmentDto =
                restTemplate.getForObject("http://department-service/api/departments/1", DepartmentDto.class);
        EmployeeDto employeeDto = mapper.map(e, EmployeeDto.class);
        employeeDto.setDepartment(departmentDto.getName());
        return employeeDto;

    }


    @Override
    public List<EmployeeDto> getAllEmployees() {
        return repository.findAll().stream().map(emp -> mapper.map(emp, EmployeeDto.class)).collect(Collectors.toList());
    }


    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto dto) {
        Employee existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setDepartmentId(dto.getDepartmentId());
        Employee updated = repository.save(existing);
        return mapper.map(updated, EmployeeDto.class);
    }


    @Override
    public void deleteEmployee(Long id) {
        Employee existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        repository.delete(existing);
    }
}