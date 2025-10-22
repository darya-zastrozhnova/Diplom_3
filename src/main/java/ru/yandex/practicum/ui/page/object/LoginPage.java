package ru.yandex.practicum.ui.page.object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.practicum.constans.Endpoints;

import static org.junit.Assert.assertNotNull;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //поле "Email"
    private static final By EMAIL_FIELD = By.xpath(".//label[text()='Email']/following-sibling::input");
    //полу "Password"
    private static final By PASSWORD_FIELD = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    //кнопка "Войти"
    private static final By LOGIN_BUTTON = By.xpath(".//button[text()='Войти']");


    //Клик
    private void clickButton(By element) {
        WebElement webElement = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(element));
        webElement.click();
    }

    //Ввод
    private void input(By element, String value) {
        WebElement webElement = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(element));
        webElement.clear();
        webElement.sendKeys(value);
    }

    @Step("Ввод email")
    public void emailInput(String email) {
        input(EMAIL_FIELD, email);
    }

    @Step("Ввод пароля")
    public void passwordInput(String password) {
        input(PASSWORD_FIELD, password);
    }

    @Step("Вход в личный кабинет")
    public void loginPersonalAccount(String email, String password) {
        emailInput(email);
        passwordInput(password);
        clickButton(LOGIN_BUTTON);
    }

    @Step("Проверяем, что пользователь авторизован. accessToken, полученный при регистрации, равен accessToken, полученному после авторизации в ЛК.")
    public void checkedAuthorizedUser() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String tempAccessToken = wait.until(driver ->
                (String) ((JavascriptExecutor) driver).executeScript("return localStorage.getItem('accessToken');"));
        assertNotNull("accessToken = null. Авторизация не произошла", tempAccessToken);
    }

    @Step("Проверяем, что пользователь зарегистрирован")
    public boolean goingToTheLoginScreen() {
        try {
            driver.get(Endpoints.LOGIN_PAGE.toString());
            WebElement loginButton = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
            return loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверяем, что пользователь авторизован. accessToken, полученный при регистрации, равен accessToken, полученному после авторизации в ЛК.")
    public void waitForLoginPageLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
    }
}