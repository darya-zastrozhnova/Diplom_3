package ru.yandex.practicum.tests;

import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.practicum.api.User;
import ru.yandex.practicum.api.UserSteps;
import ru.yandex.practicum.constans.Endpoints;
import ru.yandex.practicum.ui.page.object.HomePage;
import ru.yandex.practicum.ui.page.object.LoginPage;
import ru.yandex.practicum.ui.page.object.PersonalAccountPage;
import ru.yandex.practicum.utilits.BrowserUtilits;
import ru.yandex.practicum.utilits.ConfigReader;

public class GoToTabsTest extends BaseTestApi {

    private BrowserUtilits browserUtilits;
    private HomePage homePage;
    private WebDriver driver;
    private UserSteps userSteps = new UserSteps();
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

        driver.get(Endpoints.HOME_PAGE.toString());

        homePage = new HomePage(driver);
        homePage.personalAccountButtonClick();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginPersonalAccount(user.getEmail(), user.getPassword());
    }

    @Test
    @DisplayName("Проверка перехода по клику на «Личный кабинет»")
    public void goToPersonalAccountButtonClickTest() {
        homePage.personalAccountButtonClick();
        homePage.checkedGoToPage(Endpoints.PERSONAL_ACCOUNT_PAGE.toString());
    }

    @Test
    @DisplayName("Проверка перехода по клику на «Конструктор» ")
    public void goToConstructorButtonClickFromPersonalAccountTest() {
        homePage.personalAccountButtonClick();
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.constructorButtonClick();
        homePage.checkedGoToPage(Endpoints.HOME_PAGE.toString());
    }
    @Test
    @DisplayName("Проверка перехода по клику на «Stellar Burgers» ")
    public void goToStellarBurgersButtonClickFromPersonalAccountTest() {
        homePage.personalAccountButtonClick();
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.stellarBurgersButtonClick();
        homePage.checkedGoToPage(Endpoints.HOME_PAGE.toString());
    }

    @Test
    @DisplayName("Проверяем выход по кнопке «Выйти» в личном кабинете")
    public void exitPersonalAccountClickExitButtonTest() {
        homePage.personalAccountButtonClick();
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.exitPersonalAccount();
        homePage.personalAccountButtonClick();
        homePage.checkedUnauthorizedUser();
    }


    @After
    public void tearDown() {
        if (browserUtilits != null) {
            browserUtilits.tearDown();
        }

        userSteps.deleteUser(accessToken);
    }
}
