import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import praktikum.pages.MainPage;
import praktikum.WebDriverFactory;

import static praktikum.clients.Urls.*;


@RunWith(Parameterized.class)
public class MainPageTests {
    private WebDriver driver;
    private MainPage mainPage;
    String browser;

    @Parameterized.Parameters(name="Browser {0}")
    public static Object[][] initParams() {
        return new Object[][] {
                {"chrome"},
                {"yandex"}
        };
    }
    public MainPageTests(String browser) {
        this.browser = browser;
    }

    @Before
    @Step("Запуск браузера")
    public void setUp() {
        driver = WebDriverFactory.create(browser);
        driver.get(BASE_URL);

        mainPage = new MainPage(driver);
        mainPage.waitPageIsLoad();

    }

    @Step("Закрытие браузера")
    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }


    @Test
    @DisplayName("Переход на раздел Булки")
    @Description("Тест проверяет что пользователь может перейти в раздел Булки")
    public void checkSelectBunsSection() {
        Allure.parameter("Проверка в ", browser);

        mainPage.clickSauces();
        mainPage.clickBuns();

        Assert.assertTrue("Не перешли на раздел Булки",mainPage.isSectionSelected("Булки"));
    }

    @Test
    @DisplayName("Переход на раздел Соусы")
    @Description("Тест проверяет что пользователь может перейти в раздел Соусы")
    public void checkSelectSaucesSection() {
        Allure.parameter("Проверка в ", browser);

        mainPage.clickSauces();

        Assert.assertTrue("Не перешли на раздел Соусы",mainPage.isSectionSelected("Соусы"));
    }

    @Test
    @DisplayName("Переход на раздел Начинки")
    @Description("Тест проверяет что пользователь может перейти в раздел Начинки")
    public void checkSelectFillingsSection() {
        Allure.parameter("Проверка в ", browser);

        mainPage.clickFillings();

        Assert.assertTrue("Не перешли на раздел Начинки",mainPage.isSectionSelected("Начинки"));
    }

}
