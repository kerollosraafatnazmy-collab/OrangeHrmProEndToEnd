package OrangeHrm;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TokenManage {

    private static String accessToken;
    private static String refreshToken;

    public static String getAccessToken() {
        if (accessToken == null) {
            refreshAccessToken();
        }
        return accessToken;
    }

    public static void refreshAccessToken() {
        String currentRefreshToken = refreshToken != null ?
                refreshToken : ConfigManager.getRefreshToken();

        Response response = RestAssured
                .given()
                .baseUri("https://opensource-demo.orangehrmlive.com")
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "refresh_token")
                .formParam("refresh_token", currentRefreshToken)
                .formParam("client_id", ConfigManager.getClientId())
                .when()
                .post("/web/index.php/oauth2/token")
                .then()
                .statusCode(200)
                .extract().response();

        accessToken = response.jsonPath().getString("access_token");
        refreshToken = response.jsonPath().getString("refresh_token");

        // حفظ الـ refresh token الجديد أوتوماتيك
        ConfigManager.updateProperty("refresh.token", refreshToken);

        System.out.println("✅ Token Refreshed!");
    }

    public static void setAccessToken(String token) {
        accessToken = token;
    }

    public static void setRefreshToken(String token) {
        refreshToken = token;
    }
}