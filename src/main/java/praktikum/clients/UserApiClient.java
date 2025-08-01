package clients;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.User;
import models.UserResponse;

import static clients.Urls.*;
import static io.restassured.RestAssured.given;


public class UserApiClient {
    @Step("Регистрация пользователя")
    public Response register(User user) {
        return given()
                .baseUri(MAIN_PAGE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(CREATE_USER_ENDPOINT);
    }

    @Step("Авторизация пользователя")
    public io.restassured.response.Response login(User user) {
        return given()
                .baseUri(MAIN_PAGE_URL)
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(LOGIN_USER_ENDPOINT);
    }

    public String getAccessToken(User user) {
        Response response = login(user);
        String accessToken = null;
        if (response.statusCode() == 200) {
            UserResponse userResponse = response.as(UserResponse.class);
            accessToken = userResponse.getAccessToken();
        } else if (response.statusCode() == 401) {
            Response regResponse = register(user);
            if (regResponse.statusCode() == 200) {
                UserResponse userResponse = regResponse.as(UserResponse.class);
                accessToken = userResponse.getAccessToken();
            }
        }
        return accessToken;
    }


    @Step("Удаление пользователя")
    public void delete(String accessToken) {
        given()
                .baseUri(MAIN_PAGE_URL)
                .header("Authorization", accessToken)
                .delete(USER_ENDPOINT);
    }

}