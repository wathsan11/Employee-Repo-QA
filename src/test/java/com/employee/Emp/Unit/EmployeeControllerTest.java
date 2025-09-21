package com.employee.Emp.Unit;
import com.employee.Emp.Employee;
import com.employee.Emp.employeeRepository;
import com.employee.Emp.employeeController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.mockito.ArgumentMatchers.any;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;


public class EmployeeControllerTest {

    @Mock
    private employeeRepository emprepo;

    @InjectMocks
    private employeeController empcontroller;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addEmpTest() throws Exception{
        Employee input = new Employee(1,"John@gmail.com","Doe","John");
        when(emprepo.save(any(Employee.class))).thenReturn(input);

        ResponseEntity<Employee> response = empcontroller.addEmployee(input);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getFirstName()).isEqualTo("John");

        verify(emprepo,times(1)).save(any(Employee.class));

    }



}
