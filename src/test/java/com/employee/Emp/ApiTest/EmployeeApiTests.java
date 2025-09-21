package com.employee.Emp.ApiTest;


import io.restassured.RestAssured;
import org.glassfish.jaxb.runtime.v2.runtime.output.SAXOutput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

class EmployeeApiTests {

    @Test
    public void getAllEmployeetest(){
        var response = RestAssured.get("http://localhost:8080/api/getAllEmployee");
        System.out.println(response.body().asPrettyString());
        System.out.println(response.statusCode());
        assertEquals(200,response.statusCode());

    }

    @Test
    public void addEmployee(){
        var requestBody = """
                {
                "first_name": "Pooja",
                "last_name": "Hedge",
                "email": "pooja@gmail.com"
                }
                """;
        given()
                .header("Content-Type","application/json")
                .body(requestBody)
                .post("http://localhost:8080/api/addEmployee")
                .then()
                .body("first_name",equalTo("Pooja"));
    }

    @Test
    public void updateEmployee(){
        var requestBody = """
                {
                "first_name": "Bellatrix",
                "last_name": "Lestrange",
                "email": "bellatrix@gmail.com"
                }
                """;

        var employeeId = given()
                .header("Content-Type","application/json")
                .body(requestBody)
                .post("http://localhost:8080/api/addEmployee")
                .then()
                .statusCode(201)
                .extract()
                .path("id");

        var updateBody = """
                {
                "first_name": "Helena",
                "last_name": "Bonhamcarter",
                "email": "helena@gmail.com"
                }
                """;
        given()
                .header("Content-Type","application/json")
                .body(updateBody)
                .put("http://localhost:8080/api/update/{id}",employeeId)
                .then()
                .statusCode(200)
                .contentType("text/plain;charset=UTF-8")
                .body(equalTo("Employee updated succesfully"));



    }
}
