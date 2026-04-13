package project;

import java.util.Random;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class ProjectMain {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://49.249.28.218:8091";
    }

    @Test(priority = 1)
    public void addSingleProjectWithCreated() {
        
        Random random = new Random();
        int num = random.nextInt(2000); 

        String projectName = "Madhan_" + num;

        ProjectPojo object = new ProjectPojo();
        object.setCreatedBy("Madhan");
        object.setProjectName(projectName);
        object.setStatus("Created");
        object.setTeamSize(0);

        
        Response res = given()
                .contentType(ContentType.JSON)
                .body(object)
                .when()
                .post("/addProject");

        
        res.then()
           .assertThat()
           .statusCode(201)
           .contentType(ContentType.JSON)
           .time(Matchers.lessThan(3500L))
           .log().all();
    }

    @Test(priority = 2)
    public void addDuplicateProject() {
        
        String duplicateName = "Maddy_new";

        ProjectPojo object = new ProjectPojo();
        object.setCreatedBy("Madhan");
        object.setProjectName(duplicateName);
        object.setStatus("Created");
        object.setTeamSize(0);
       
          RestAssured.given()
                .contentType(ContentType.JSON)
                .body(object)
                
                .when()
                .post("/addProject")
        
            .then()
           .statusCode(409)    
           .log().all();
    }
}