package ru.yandex.practicum.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.SC_OK;

public class UserSteps {

    public static final String USER = "/api/auth/register";
    public static final String LOGIN = "/api/auth/login";

    private Response response;
//создание пользователя
    @Step
    public ValidatableResponse createUser(User user) {
        response = given()
                .body(user)
                .when()
                .post(USER)
                .then()
                .extract().response();
        return response.then();
    }
    //получение accessToken
    @Step
    public String extractAccessToken() {
        if (response == null) {
            throw new IllegalStateException("Response is not initialized. Did you call createUser or login?");
        }
        return response
                .path("accessToken");
    }
    //получение refreshToken
    @Step
    public String extractRefreshToken() {
        if (response == null) {
            throw new IllegalStateException("Response is not initialized. Did you call createUser or login?");
        }
        return response
                .path("refreshToken");
    }
//Проверка успешной авторизации зарегистрированного пользователя
    @Step
    public void checkedSuccessLoginResponse(Response response) {

        response
                .then()
                .statusCode(SC_OK);
    }

    //вход под существующим пользователем
    @Step
    public ValidatableResponse login(User user) {
        return given()
                .body(user)
                .when()
                .post(LOGIN)
                .then();
    }

    //вход с неверным паролем
//    @Step
//    public ValidatableResponse wrongPassword(User user) {
//        return given()
//                .body(user)
//                .when()
//                .post(LOGIN)
//                .then();
//    }

    //удаление пользователя
    @Step
    public ValidatableResponse deleteUser(String token) {
        return given()
                .header("Authorization", token)
                .when()
                .delete("/api/auth/user")
                .then();
    }

}
