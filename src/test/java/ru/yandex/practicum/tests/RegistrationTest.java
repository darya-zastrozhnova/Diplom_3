package ru.yandex.practicum.tests;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.api.User;
import ru.yandex.practicum.api.UserSteps;
import ru.yandex.practicum.constans.Endpoints;
import ru.yandex.practicum.ui.page.object.LoginPage;
import ru.yandex.practicum.ui.page.object.RegistrationPage;
import ru.yandex.practicum.utilits.BrowserUtilits;
import ru.yandex.practicum.utilits.ConfigReader;
import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTestApi {
    private BrowserUtilits browserUtilits;
    private WebDriver driver;
    private UserSteps userSteps;
    private User user;
    private RegistrationPage registrationPage;
    private Response response;
    private String accessToken;
    private boolean shouldDeleteUser = false;
    private LoginPage loginPage;

    @Before
    public void before() {
        browserUtilits = new BrowserUtilits(ConfigReader.getProperty("browser"));
        driver = browserUtilits.getDriver();
        driver.manage().window().maximize();
        user = new User();
        registrationPage = new RegistrationPage(driver);
        RestAssured.baseURI = Endpoints.REGISTRATION_PAGE.toString();
        userSteps = new UserSteps();
        loginPage = new LoginPage(driver);

    }

    @Test
    @DisplayName("Тест успешной регистрации пользователя")
    public void registrationUserTest() {
        driver.get(Endpoints.REGISTRATION_PAGE.toString());
        String name = RandomStringUtils.randomAlphabetic(12);
        String email = RandomStringUtils.randomAlphanumeric(10) + "@example.com";
        String password = RandomStringUtils.randomAlphabetic(12);
        registrationPage.registration(name, email, password);
        ValidatableResponse validatableResponse = userSteps.createUser(user);
        response = validatableResponse.extract().response();
        accessToken = userSteps.extractAccessToken();
        userSteps.checkedSuccessLoginResponse(response);
        loginPage = new LoginPage(driver);
        loginPage.waitForLoginPageLoaded();
        assertTrue("Должен отображаться экран логина после успешной регистрации", loginPage.goingToTheLoginScreen());
        loginPage.loginPersonalAccount(email, password);
        shouldDeleteUser = true;
    }


    @Test
    @DisplayName("Появляется ошибка \"Некорректный пароль\" при заполнении пароля длинной менее 6 символов")
    public void passwordFieldLessThenSixCharactersRegistrationUserTest() {
        driver.get(Endpoints.REGISTRATION_PAGE.toString());
        String shortPassword = RandomStringUtils.randomAlphabetic(1, 5);
        registrationPage.passwordInput(shortPassword);
        registrationPage.isErrorPasswordVisible();
        driver.findElement(By.tagName("body")).click();
        assertTrue("Ошибка пароля не отображается", registrationPage.isErrorPasswordVisible());
    }


    @After
    public void tearDown() {
        if (browserUtilits != null) {
            browserUtilits.tearDown();
        }

        if (shouldDeleteUser) {
            userSteps.deleteUser(accessToken);
        }
    }
}
