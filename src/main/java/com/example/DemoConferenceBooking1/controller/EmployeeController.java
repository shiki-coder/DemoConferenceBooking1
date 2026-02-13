package com.example.DemoConferenceBooking1.controller;

import com.example.DemoConferenceBooking1.dto.EmployeeDTO;
import com.example.DemoConferenceBooking1.entity.Employee;
import com.example.DemoConferenceBooking1.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    // Get all employees
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // For JSON
    @PostMapping("/import")
    public ResponseEntity<EmployeeDTO> importEmployee(@RequestBody Employee employee){
        EmployeeDTO dto = employeeService.saveEmployee(employee);
        return ResponseEntity.ok(dto);
    }

    // For CSV Import
    @PostMapping("/import-csv")
    public ResponseEntity<String> importEmployeesCSV(
            @RequestParam("file") MultipartFile file){

        employeeService.importFromCSV(file);
        return ResponseEntity.ok("CSV Imported Successfully");
    }
}


