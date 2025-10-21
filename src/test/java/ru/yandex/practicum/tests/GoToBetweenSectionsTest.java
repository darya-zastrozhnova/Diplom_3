package ru.yandex.practicum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.constans.Endpoints;
import ru.yandex.practicum.ui.page.object.HomePage;
import ru.yandex.practicum.utilits.BrowserUtilits;
import ru.yandex.practicum.utilits.ConfigReader;
import static org.junit.Assert.assertEquals;



public class GoToBetweenSectionsTest {

    private BrowserUtilits browserUtilits;
    private WebDriver driver;
    private HomePage homePage;

    @Before
    public void setUp() {
        browserUtilits = new BrowserUtilits(ConfigReader.getProperty("browser"));
        driver = browserUtilits.getDriver();
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        driver.get(Endpoints.HOME_PAGE.toString());
    }
    @Test
    @DisplayName("Проверка переходов между разделами в конструкторе")
    public void tabsChooseBunTest() {
        String expectedTabName;
        String actualTabName;

        homePage.chooseFilling(); // Булки выбраны по-умолчанию, поэтому меняем начальное состояние
        homePage.chooseBun();
        expectedTabName = "Булки";
        actualTabName = homePage.getActiveChooseTab().getText();
        assertEquals(expectedTabName, actualTabName);
    }

    @Test
    @DisplayName("Проверка переходов между разделами в конструкторе")
    public void tabsChooseSauceTest() {
        String expectedTabName;
        String actualTabName;

        homePage.chooseSauce();
        expectedTabName = "Соусы";
        actualTabName = homePage.getActiveChooseTab().getText();
        assertEquals(expectedTabName, actualTabName);
    }

    @Test
    @DisplayName("Проверка переходов между разделами в конструкторе")
    public void tabsChooseFillingTest() {
        String expectedTabName;
        String actualTabName;

        homePage.chooseFilling();
        expectedTabName = "Начинки";
        actualTabName = homePage.getActiveChooseTab().getText();
        assertEquals(expectedTabName, actualTabName);
    }

    @After
    public void tearDown() {
        if (browserUtilits != null) {
            browserUtilits.tearDown();
        }
    }
}
