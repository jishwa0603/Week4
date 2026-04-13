package apidependency;

import java.util.Random;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class ProjectWithEmp {

    private String sharedProjectName;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://49.249.28.218:8091";
    }

    @Test(priority = 1)
    public void createProject() {
        Random random = new Random();
        sharedProjectName = "JISHWA_PROJ_" + random.nextInt(5000);

        ProjectPOJO projectBody = new ProjectPOJO("jishwa", sharedProjectName, "Created", 0);

        Response res = given()
                .contentType(ContentType.JSON)
                .body(projectBody)
                .when()
                .post("/addProject");

        res.then().log().all();
        Assert.assertEquals(res.getStatusCode(), 201, "Project creation failed!");

        System.out.println("--- Project Created: " + sharedProjectName + " ---");
    }

    @Test(priority = 2, dependsOnMethods = "createProject")
    public void addEmployeeToProject() {
        long time = System.currentTimeMillis();
        String uniqueUser = "jishwa_" + time;
        String uniqueEmail = "jishwa" + time + "@gmail.com";

        EmployeePOJO empBody = new EmployeePOJO(
                "SDET",
                "15/08/1998",
                uniqueEmail,
                "jishwa",
                3,
                "9887766554",
                sharedProjectName,
                "ROLE_ADMIN",
                uniqueUser
        );

        Response res = given()
                .contentType(ContentType.JSON)
                .body(empBody)
                .when()
                .post("/employees");

        res.then()
           .assertThat()
           .statusCode(201)
           .body("msg", Matchers.equalTo("Employee Added Successfully"))
           .log().all();

        System.out.println("--- Employee Added to Project: " + sharedProjectName + " ---");
    }
}