package OrangeHrm.TestCase;

import OrangeHrm.ConfigManager;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Token {

    @Test(priority = 1, description = "TC-AUTH-001: Get Access Token via PKCE")
    public void CreateToken() {

        Response response = given()
                .baseUri("https://opensource-demo.orangehrmlive.com")
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "authorization_code")
                .formParam("code", ConfigManager.get("auth.code"))
                .formParam("client_id", ConfigManager.getClientId())
                .formParam("redirect_uri", ConfigManager.get("redirect.uri"))
                .formParam("code_verifier", ConfigManager.get("code.verifier"))
                .when()
                .post("/web/index.php/oauth2/token")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .extract().response();

        String newRefreshToken = response.jsonPath().getString("refresh_token");
        String accessToken = response.jsonPath().getString("access_token");

        ConfigManager.updateProperty("refresh.token", newRefreshToken);

        System.out.println("✅ Access Token: " + accessToken);
        System.out.println("✅ Refresh Token saved automatically!");

        Assert.assertNotNull(accessToken);
        Assert.assertNotNull(newRefreshToken);
    }

    @Test(priority = 2, description = "TC-AUTH-002: Refresh Access Token")
    public void RefreshToken() {

        Response response = given()
                .baseUri("https://opensource-demo.orangehrmlive.com")
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "refresh_token")
                .formParam("client_id", ConfigManager.getClientId())
                .formParam("refresh_token", ConfigManager.getRefreshToken())
                .when()
                .post("/web/index.php/oauth2/token")
                .then()
                .log().all()
                .assertThat().statusCode(200)
                .extract().response();

        String newRefreshToken = response.jsonPath().getString("refresh_token");
        ConfigManager.updateProperty("refresh.token", newRefreshToken);

        System.out.println("✅ Token Refreshed!");
        Assert.assertNotNull(newRefreshToken);
    }

    @Test(priority = 3, description = "TC-AUTH-003: Refresh Token - Invalid")
    public void RefreshToken_Invalid() {

        given()
                .baseUri("https://opensource-demo.orangehrmlive.com")
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "refresh_token")
                .formParam("client_id", "")
                .formParam("refresh_token", "")
                .when()
                .post("/web/index.php/oauth2/token")
                .then()
                .log().all()
                .assertThat().statusCode(400);

        System.out.println("✅ Invalid Refresh Token Passed!");
    }
}