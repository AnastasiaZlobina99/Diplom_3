package praktikum.clients;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import praktikum.models.User;
import praktikum.models.UserResponse;

import static praktikum.clients.Urls.*;
import static io.restassured.RestAssured.given;


public class UserApiClient {

    /**
     * Базовая конфигурация запроса
     * @return подготовленный RequestSpecification
     */
    private RequestSpecification baseRequest() {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json");
    }

    /**
     * Регистрация нового пользователя
     * @param user объект пользователя
     * @return ответ сервера
     */
    @Step("Регистрация пользователя")
    public Response register(User user) {
        return baseRequest()
                .body(user)
                .when()
                .post(CREATE_USER);
    }

    /**
     * Авторизация пользователя
     * @param user объект пользователя
     * @return ответ сервера с access token
     */
    @Step("Авторизация пользователя")
    public Response login(User user) {
        return baseRequest()
                .body(user)
                .when()
                .post(LOGIN_USER);
    }



    /**
     * Получает access token пользователя.
     * При необходимости автоматически регистрирует пользователя.
     * @param user объект пользователя
     * @return access token или null при неудаче
     */
    public String getAccessToken(User user) {
        // Пытаемся авторизовать существующего пользователя
        Response loginResponse = login(user);

        if (loginResponse.getStatusCode() == 200) {
            // Успешная авторизация - извлекаем токен
            return loginResponse.as(UserResponse.class).getAccessToken();
        }
        else if (loginResponse.getStatusCode() == 401) {
            // Неудачная авторизация - регистрируем нового пользователя
            Response registerResponse = register(user);

            if (registerResponse.getStatusCode() == 200) {
                // Успешная регистрация - извлекаем токен
                return registerResponse.as(UserResponse.class).getAccessToken();
            }
        }

        // Возвращаем null если ни одна операция не удалась
        return null;
    }

    @Step("Удаление пользователя")
    public void delete(String accessToken) {
        given()
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .delete(USER);
    }

}