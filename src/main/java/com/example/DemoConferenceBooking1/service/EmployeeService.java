package com.example.DemoConferenceBooking1.service;


import com.example.DemoConferenceBooking1.dto.EmployeeDTO;
import com.example.DemoConferenceBooking1.entity.Department;
import com.example.DemoConferenceBooking1.entity.Employee;
import com.example.DemoConferenceBooking1.repository.DepartmentRepository;
import com.example.DemoConferenceBooking1.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository){
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // Get all employees
    public List<EmployeeDTO> getAllEmployees(){
        return employeeRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Save employee (JSON Import)
    public EmployeeDTO saveEmployee(Employee employee){
        Employee saved = employeeRepository.save(employee);
        return mapToDTO(saved);
    }

    // CSV Import Logic
    public void importFromCSV(MultipartFile file){

        try(BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(file.getInputStream()))){

            String line;
            reader.readLine(); // skip header

            while((line = reader.readLine()) != null){

                String[] data = line.split(",");

                Employee emp = new Employee();
                emp.setName(data[0]);
                emp.setEmail(data[1]);
                emp.setEmployeeCode(data[2]);

                // Map departmentId → Department entity
                Long deptId = Long.parseLong(data[3]);

                Department dept = departmentRepository.findById(deptId)
                        .orElseThrow(() -> new RuntimeException("Department not found"));

                emp.setDepartment(dept);

                employeeRepository.save(emp);
            }
        }
        catch(Exception e){
            throw new RuntimeException("CSV Import Failed");
        }
    }

    // Entity → DTO Mapping
    private EmployeeDTO mapToDTO(Employee employee){
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setEmployeeCode(employee.getEmployeeCode());

        if(employee.getDepartment() != null){
            dto.setDepartmentId(employee.getDepartment().getId());
        }
        return dto;
    }
}


