package employee;

import static io.restassured.RestAssured.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EmpMain {

    @BeforeClass
    public void setup() {
        baseURI = "http://49.249.28.218:8091";
    }

    @Test
    public void addEmployee() {
        
        long time = System.currentTimeMillis();
        String uniqueUser = "Maddy_" + time;
        String uniqueEmail = "Maddy" + time + "@gmail.com";
        
        EmpPojo emp = new EmpPojo(
                "SE", "26/05/2004", uniqueEmail, "Madan", 
                2, "9876543210", "RMG", "Developer", uniqueUser
        );

        Response res = given()
                .contentType(ContentType.JSON)
                .body(emp)  
                .post("/employees");

        System.out.println("Status: " + res.getStatusCode());
        Assert.assertEquals(res.getStatusCode(), 201);
        
        
        Assert.assertEquals(res.jsonPath().getString("msg"), "Employee Added Successfully");
    }

    @Test
    public void addEmployeeWithoutEmail() {
        String uniqueUser = "Lokesh_" + System.currentTimeMillis();

       
        EmpPojo emp = new EmpPojo(
                "SE", "12/05/2002", null, "Lokesh", 
                2, "9876453210", "RMG", "Developer", uniqueUser
        );

        Response res = given()
                .contentType(ContentType.JSON)
                .body(emp)
                .post("/employees");

        System.out.println("Negative Status: " + res.getStatusCode());

        
        Assert.assertEquals(res.getStatusCode(), 500);
      
        
        System.out.println("Test Passed: Server successfully crashed as expected!");
    }
}