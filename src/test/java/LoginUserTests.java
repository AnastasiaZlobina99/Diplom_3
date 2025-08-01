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
import praktikum.pages.ForgotPasswordPage;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.RegisterPage;
import praktikum.WebDriverFactory;

import static praktikum.clients.Urls.*;


@RunWith(Parameterized.class)
public class LoginUserTests {
    private WebDriver driver;
    private LoginPage loginPage;
    private MainPage mainPage;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;
    private User user;
    UserApiClient userApiClient;
    String browser;

    // Параметризация для запуска тестов в разных браузерах
    @Parameterized.Parameters(name="Браузер: {0}")
    public static Object[][] initParams() {
        return new Object[][] {
                {"chrome"},
                {"yandex"}
        };
    }
    public LoginUserTests(String browser) {
        this.browser = browser;
    }

    @Before
    @Step("Инициализация тестового окружения")
    public void setUp() {
        // Создание драйвера для указанного браузера
        driver = WebDriverFactory.create(browser);
        driver.get(BASE_URL);

        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        // Создание и регистрация тестового пользователя
        userApiClient = new UserApiClient();
        user = User.generateRandomUser();
        userApiClient.register(user);

    }

    @Step("Очистка тестового окружения")
    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        userApiClient = new UserApiClient();
        userApiClient.delete(userApiClient.getAccessToken(user));
    }



    @Test
    @DisplayName("Авторизация по кнопке «Войти в аккаунт» на главной")
    @Description("Тест проверяет что пользователь может аворизоваться с главной страницы")
    public void checkUserLoginMainPage() {
        Allure.parameter("Проверка в ", browser);

        mainPage.waitPageIsLoad();
        mainPage.clickAuth();
        loginPage.waitFormIsLoad();
        loginPage.login(user);
        mainPage.waitPageIsLoad();

        Assert.assertTrue("Авторизация не выполнена", mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Авторизация по кнопке «Личный кабинет» на главной")
    @Description("Тест проверяет что пользователь может аворизоваться через личный кабинет")
    public void checkUserLoginAccountLink() {
        Allure.parameter("Проверка в ", browser);

        mainPage.waitPageIsLoad();
        mainPage.clickAccount();
        loginPage.waitFormIsLoad();
        loginPage.login(user);
        mainPage.waitPageIsLoad();

        Assert.assertTrue("Авторизация не выполнена", mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Авторизация по кнопке «Войти» на форме регистрации")
    @Description("Тест проверяет что пользователь может аворизоваться при переходе из формы решистрации")
    public void checkUserLoginFromRegistration() {
        Allure.parameter("Проверка в ", browser);

        registerPage = new RegisterPage(driver);
        driver.get(REGISTER_PAGE_URL);

        registerPage.waitFormIsLoad();
        registerPage.clickAuthLink();
        loginPage.waitFormIsLoad();
        loginPage.login(user);
        mainPage.waitPageIsLoad();

        Assert.assertTrue("Авторизация не выполнена", mainPage.isOrderButtonVisible());
    }

    @Test
    @DisplayName("Авторизация по кнопке «Войти» на форме восстановления пароля")
    @Description("Тест проверяет что пользователь может аворизоваться при переходе из формы восстановления пароля")
    public void checkUserLoginFromForgotPassword() {
        Allure.parameter("Проверка в ", browser);

        forgotPasswordPage = new ForgotPasswordPage(driver);
        driver.get(FORGOT_PASSWORD_PAGE_URL);

        forgotPasswordPage.waitFormIsLoad();
        forgotPasswordPage.clickAuthLink();
        loginPage.waitFormIsLoad();
        loginPage.login(user);
        mainPage.waitPageIsLoad();

        Assert.assertTrue("Авторизация не выполнена", mainPage.isOrderButtonVisible());
    }
}
