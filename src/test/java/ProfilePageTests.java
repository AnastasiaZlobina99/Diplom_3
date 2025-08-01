import praktikum.clients.UserApiClient;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import praktikum.models.User;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.ProfilePage;
import praktikum.WebDriverFactory;

import static praktikum.clients.Urls.*;


@RunWith(Parameterized.class)
public class ProfilePageTests {
    private WebDriver driver;
    private MainPage mainPage;
    private ProfilePage profilePage;

    private LoginPage loginPage;
    private User user;
    UserApiClient userApiClient;
    String browser;

    @Parameterized.Parameters(name="Browser {0}")
    public static Object[][] initParams() {
        return new Object[][] {
                {"chrome"},
                {"yandex"}
        };
    }
    public ProfilePageTests(String browser) {
        this.browser = browser;
    }


    @Before
    @Step("Запуск браузера, подготовка данных для теста")
    public void setUp() {
        driver = WebDriverFactory.create(browser);
        driver.get(BASE_URL);

        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        userApiClient = new UserApiClient();

        user = User.generateRandomUser();
        userApiClient.register(user);

        mainPage.waitPageIsLoad();
        mainPage.clickAuth();

        loginPage.waitFormIsLoad();
        loginPage.login(user);

        mainPage.waitPageIsLoad();

    }

    @Step("Закрытие браузера, удаление данных для теста")
    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        userApiClient = new UserApiClient();
        userApiClient.delete(userApiClient.getAccessToken(user));
    }

    @Test
    @DisplayName("Переход в личный кабинет")
    @Description("Тест проверяет что пользователь может перейти с главной страницы в Личный кабинет")
    public void checkOpenProfilePage() {
        Allure.parameter("Проверка в ", browser);

        profilePage = new ProfilePage(driver);

        mainPage.clickAccount();
        profilePage.waitFormIsLoad();

        Assert.assertTrue("Не произошел переход в Личный Кабинет",driver.getCurrentUrl().contains("/account/profile"));
    }
    @Test
    @DisplayName("Переход в Конструктор через кнопку Конструктор")
    @Description("Тест проверяет что пользователь может перейти из Личный кабинета ы Конструктор по кнопке в шапке")
    public void checkOpenConstructorFromHeaderLink() {
        Allure.parameter("Проверка в ", browser);

        mainPage.clickAccount();
        profilePage = new ProfilePage(driver);

        profilePage.waitFormIsLoad();
        profilePage.clickConstructor();
        mainPage.waitPageIsLoad();

        Assert.assertTrue("Конструктор не загружен", mainPage.isConstructorVisible());
    }

    @Test
    @DisplayName("Выход из профиля")
    @Description("Тест проверяет что пользователь может разлогиниться в Личном кабинете")
    public void checkLogout() {
        Allure.parameter("Проверка в ", browser);

        mainPage.clickAccount();
        profilePage = new ProfilePage(driver);

        profilePage.waitFormIsLoad();
        profilePage.clickExit();

        loginPage.waitFormIsLoad();

        Assert.assertTrue("Не произошел редирект на форму авторизации",driver.getCurrentUrl().contains("/login"));
    }

}