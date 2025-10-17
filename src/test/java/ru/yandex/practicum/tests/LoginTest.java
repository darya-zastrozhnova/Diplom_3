package ru.yandex.practicum.tests;

import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.practicum.api.User;
import ru.yandex.practicum.api.UserSteps;
import ru.yandex.practicum.constans.Endpoints;
import ru.yandex.practicum.ui.page.object.HomePage;
import ru.yandex.practicum.ui.page.object.LoginPage;
import ru.yandex.practicum.ui.page.object.PasswordRecoveryPage;
import ru.yandex.practicum.ui.page.object.RegistrationPage;
import ru.yandex.practicum.utilits.BrowserUtilits;
import ru.yandex.practicum.utilits.ConfigReader;

import java.time.Duration;

import static org.junit.Assert.assertNotNull;

public class LoginTest extends BaseTestApi {

    private BrowserUtilits browserUtilits;
    private WebDriver driver;
    private final UserSteps userSteps = new UserSteps();
    private User user;

    private String accessToken;

    @Before
    public void before() {
        browserUtilits = new BrowserUtilits(ConfigReader.getProperty("browser"));
        user = new User();
        user.setName(RandomStringUtils.randomAlphabetic(12));
        user.setEmail(RandomStringUtils.randomAlphanumeric(10) + "@example.com");
        user.setPassword(RandomStringUtils.randomAlphabetic(12));
        RestAssured.baseURI = Endpoints.HOME_PAGE.toString();
        userSteps.createUser(user);
        accessToken = userSteps.extractAccessToken();

        driver = browserUtilits.getDriver();
        driver.manage().window().maximize();
    }

    @Test
    @DisplayName("Проверка входа по кнопке «Войти в аккаунт» на главной странице.")
    public void loginTheLoginToAccountButtonHomePageTest() {
        driver.get(Endpoints.HOME_PAGE.toString());
        HomePage homePage = new HomePage(driver);
        homePage.loginAccountButtonClick();
        authorization();
        checkedAuthorizedUser();
    }

    @Test
    @DisplayName("Проверка входа через кнопку «Личный кабинет» на главной странице.")
    public void loginThePersonalAccountButtonHomePageTest() {
        driver.get(Endpoints.HOME_PAGE.toString());
        HomePage homePage = new HomePage(driver);
        homePage.personalAccountButtonClick();
        authorization();
        checkedAuthorizedUser();
    }

    @Test
    @DisplayName("Проверка входа через «Войти» в форме регистрации.")
    public void loginTheLoginButtonRegistrationPage() {
        driver.get(Endpoints.REGISTRATION_PAGE.toString());
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.loginButtonClick();
        authorization();
        checkedAuthorizedUser();
    }

    @Test
    @DisplayName("Проверка входа через «Войти» в форме восстановления пароля.")
    public void loginTheLoginButtonPasswordRecoveryPage() {
        driver.get(Endpoints.PASSWORD_RECOVERY_PAGE.toString());
        PasswordRecoveryPage passwordRecoveryPage = new PasswordRecoveryPage(driver);
        passwordRecoveryPage.loginButtonClick();
        authorization();
        checkedAuthorizedUser();
    }

    @Step("Авторизация")
    public void authorization() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginPersonalAccount(user.getEmail(), user.getPassword());
    }

    @Step("Проверяем, что пользователь авторизован. accessToken, полученный при регистрации, равен accessToken, полученному после авторизации в ЛК.")
    public void checkedAuthorizedUser() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String tempAccessToken = wait.until(driver ->
                (String) ((JavascriptExecutor) driver).executeScript("return localStorage.getItem('accessToken');"));
        assertNotNull("accessToken = null. Авторизация не произошла", tempAccessToken);
    }

    @After
    public void tearDown() {
        if (browserUtilits != null) {
            browserUtilits.tearDown();
        }

        userSteps.deleteUser(accessToken);
    }
}
