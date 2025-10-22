package ru.yandex.practicum.ui.page.object;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private static final By LOGIN_ACCOUNT_BUTTON = By.xpath(".//button[text()='Войти в аккаунт']");
    private static final By PERSONAL_ACCOUNT_BUTTON = By.linkText("Личный Кабинет");

    private final By BUNS = By.xpath("//div[contains(@class, \"tab_tab\")]//span[contains(text(),\"Булки\")]//parent::div");
    private final By SAUCES = By.xpath("//div[contains(@class, \"tab_tab\")]//span[contains(text(),\"Соусы\")]//parent::div");
    private final By FILINGS = By.xpath("//div[contains(@class, \"tab_tab\")]//span[contains(text(),\"Начинки\")]//parent::div");
    private final By CHOOSE_ACTIVE_TAB_LOCATOR = By.xpath("//section[contains(@class, \"BurgerIngredients_ingredients\")]//div[contains(@class, \"tab_tab_type_current\")]");

    public WebElement findElement (By element) {
        return driver.findElement(element);
    }

    @Step("Клик на элемент")
    public void clickButton (By element) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(element));
        driver.findElement(element).click();
    }

    @Step("Переход на страницу авторизации через кнопку \"Войти в аккаунт\"")
    public void loginAccountButtonClick() {
        clickButton(LOGIN_ACCOUNT_BUTTON);
    }

    @Step("Нажимаем на кнопку \"Личный кабинет\"")
    public void personalAccountButtonClick() {
        clickButton(PERSONAL_ACCOUNT_BUTTON);
    }

    @Step("Переход к разделу «Булки» в конструкторе")
    public final void chooseBun() {
        WebElement element = driver.findElement(BUNS);
        element.click();
    }

    @Step("Переход к разделу «Соусы» в конструкторе")
    public final void chooseSauce() {
        WebElement element = driver.findElement(SAUCES);
        element.click();
    }

    @Step("Переход к разделу «Начинки» в конструкторе")
    public final void chooseFilling() {
        WebElement element = driver.findElement(FILINGS);
        element.click();
    }

    @Step("Проверяем переход")
    public void checkedGoToPage(String expectedUrl) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        assertEquals("Открыта не та страница!", expectedUrl, actualUrl);
    }

    @Step("Проверяем, что произошла деавторизация пользователя")
    public void checkedUnauthorizedUser() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        boolean tempAccessToken = (boolean) wait.until(driver ->
                ((JavascriptExecutor) driver).executeScript("return localStorage.getItem('accessToken') === null;"));
        assertTrue("accessToken != null. Деавторизация не произошла", tempAccessToken);
    }

    public final WebElement getActiveChooseTab()
    {
        return driver.findElement(CHOOSE_ACTIVE_TAB_LOCATOR);
    }

}
