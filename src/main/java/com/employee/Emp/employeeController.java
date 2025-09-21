package com.employee.Emp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class employeeController {

    @Autowired
    private employeeRepository empRepo;

    @GetMapping("/getAllEmployee")
    public ResponseEntity<List<Employee>> getAllEmployee()
    {
        return ResponseEntity.ok(empRepo.findAll());
    }

    @PostMapping("/addEmployee")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee newEmployee)
    {
        Employee saved = empRepo.save(newEmployee);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }


    @GetMapping("/findEmployee/{id}")
    public ResponseEntity<?> findEmp(@PathVariable int id) {
        if (id < 0) {
            return ResponseEntity.badRequest().body("ID can not be less than zero");
        }

        Optional<Employee> emp = empRepo.findById(id);

        if (emp.isPresent()) {
            Employee foundEmployee = emp.get();
            ResponseEntity<Employee> response = ResponseEntity.ok(foundEmployee);
            return response;
        }
        else
        {
            ResponseEntity<String> notFoundResponse = ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Employee Not Found");
            return notFoundResponse;

        }
    }

    @PutMapping("/update/{id}")
    public  ResponseEntity<?> updateEmployee(@PathVariable int id,@RequestBody Employee updateData)
    {
        Optional<Employee> optionalEmployee = empRepo.findById(id);

        if(optionalEmployee.isPresent())
        {
            Employee emp = optionalEmployee.get();
            emp.setFirstName(updateData.getFirstName());
            emp.setLastName(updateData.getLastName());
            emp.setEmail(updateData.getEmail());
            empRepo.save(emp);
            return ResponseEntity.ok("Employee updated succesfully");
        }
        else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int id)
    {
        if(!empRepo.existsById(id))
        {
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
        }

        empRepo.deleteById(id);
        return  ResponseEntity.ok("Employee removed succesfully");
    }
}
