package ru.yandex.practicum.tests;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.api.User;
import ru.yandex.practicum.api.UserSteps;
import ru.yandex.practicum.constans.Endpoints;
import ru.yandex.practicum.ui.page.object.RegistrationPage;
import ru.yandex.practicum.utilits.BrowserUtilits;
import ru.yandex.practicum.utilits.ConfigReader;
import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTestApi {
    private BrowserUtilits browserUtilits;
    private WebDriver driver;
    private UserSteps userSteps = new UserSteps();
    private User user = new User();
    private RegistrationPage registrationPage;
    private Response response;
    private String accessToken;
    private boolean shouldDeleteUser = false;

    @Before
    public void before() {
        browserUtilits = new BrowserUtilits(ConfigReader.getProperty("browser"));
        driver = browserUtilits.getDriver();
        driver.manage().window().maximize();
        driver.get(Endpoints.REGISTRATION_PAGE.toString());
        registrationPage = new RegistrationPage(driver);

        user = new User();
        user.setName(RandomStringUtils.randomAlphabetic(12));
        user.setEmail(RandomStringUtils.randomAlphanumeric(10) + "@example.com");
        user.setPassword(RandomStringUtils.randomAlphabetic(12));
    }

    @Test
    @DisplayName("Тест успешной регистрации пользователя")
    public void registrationUserTest() {
        RestAssured.baseURI = Endpoints.HOME_PAGE.toString();
        registrationPage.registration(user.getName(), user.getEmail(), user.getPassword());
        userSteps.login(user);
        accessToken = userSteps.extractAccessToken();
        shouldDeleteUser = true;
        userSteps.checkedSuccessLoginResponse(response);
    }

    @Test
    @DisplayName("Появляется ошибка \"Некорректный пароль\" при заполнении пароля длинной менее 6 символов")
    public void passwordFieldLessThenSixCharactersRegistrationUserTest() {
        String shortPassword = RandomStringUtils.randomAlphabetic(1, 5);
        registrationPage.passwordInput(shortPassword);
        driver.findElement(By.tagName("body")).click();
        checkedIsVisible();
    }

    @Step("Проверка видимости ошибки пароля объекта")
    public void checkedIsVisible() {
        assertTrue("Ошибка пароля не отображается", registrationPage.findElementErrorPassword().isDisplayed());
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
