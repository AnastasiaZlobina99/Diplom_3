package praktikum.pages;

import io.qameta.allure.Step;
import praktikum.models.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private static final Duration DEFAULT_WAIT_TIMEOUT = Duration.ofSeconds(10);

    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath(".//input[@name='Пароль']");
    private final By authButton = By.xpath(".//button[text()='Войти']");
    private final By registerLink = By.xpath(".//a[@href='/register']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Вводим email при авторизации")
    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }
    @Step("Вводим пароль при авторизации")
    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }
    @Step("Нажимаем на кнопку авторизации")
    public void clickAuth() {
        driver.findElement(authButton).click();
    }

    @Step("Авторизация")
    public void login(User user){
        waitFormIsLoad();
        enterEmail(user.getEmail());
        enterPassword(user.getPassword());
        clickAuth();
    }

    public void waitFormIsLoad() {
        new WebDriverWait(driver, DEFAULT_WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(authButton));
    }
}
