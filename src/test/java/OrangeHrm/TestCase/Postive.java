package OrangeHrm.TestCase;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Postive {
    @Test
    public void CreateEducation() {

        String body = "{\n" +
                "  \"name\": \"Bachelor of information Technolo" +
                "}";
        given()
                .baseUri("https://opensource-demo.orangehrmlive.com")
                .contentType(ContentType.JSON)
                .body(body)
                .when().post("/api/v2/admin/educations")
                .then().log().all()
                .assertThat().statusCode(200);
    }


}

