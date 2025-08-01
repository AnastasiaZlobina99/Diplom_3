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
import praktikum.pages.RegisterPage;
import praktikum.WebDriverFactory;

import static praktikum.clients.Urls.*;


@RunWith(Parameterized.class)
public class RegisterUserTests {
    private WebDriver driver;
    private RegisterPage registerPage;
    private User user;
    String browser;

    @Parameterized.Parameters(name="Browser {0}")
    public static Object[][] initParams() {
        return new Object[][] {
                {"chrome"},
                {"yandex"}
        };
    }
    public RegisterUserTests(String browser) {
        this.browser = browser;
    }

    @Before
    @Step("Запуск браузера, подготовка данных для теста")
    public void setUp() {
        driver = WebDriverFactory.create(browser);
        driver.get(REGISTER_PAGE_URL);
        driver.manage().window().maximize();

        registerPage = new RegisterPage(driver);

        user = User.generateRandomUser();
    }

    @After
    @Step("Закрытие браузера, удаление данных для теста")
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        UserApiClient userApiClient = new UserApiClient();
        userApiClient.delete(userApiClient.getAccessToken(user));
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Тест проверяет что пользователь может зарегистрироваться")
    public void checkUserRegistration() {
        Allure.parameter("Проверка в ", browser);

        registerPage.enterName(user.getName());
        registerPage.enterEmail(user.getEmail());
        registerPage.enterPassword(user.getPassword());
        registerPage.clickRegister();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitFormIsLoad();

        Assert.assertTrue("Не произошел редирект на форму авторизации",driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @DisplayName("Попытка регистрации с коротким паролем")
    @Description("Тест проверяет что при вводе пароля менее 6 символом пользователь видит ошибку")
    public void checkShortPasswordRegistration() {
        Allure.parameter("Проверка в ", browser);

        registerPage.enterName(user.getName());
        registerPage.enterEmail(user.getEmail());
        registerPage.enterPassword("12345");
        registerPage.clickRegister();
        registerPage.waitErrorIsVisible();

        Assert.assertEquals("Некорректный текст ошибки","Некорректный пароль",registerPage.getErrorText());
    }
}
