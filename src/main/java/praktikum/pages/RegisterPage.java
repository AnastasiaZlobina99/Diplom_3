package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;


    private static final By NAME_INPUT = By.xpath("//label[text()='Имя']/following-sibling::input");
    private static final By EMAIL_INPUT = By.xpath("//label[text()='Email']/following-sibling::input");
    private static final By PASSWORD_INPUT = By.xpath(".//input[@name='Пароль']");
    private static final By REGISTER_BUTTON = By.xpath(".//button[text()='Зарегистрироваться']");
    private static final By INPUT_ERROR_LABEL = By.className("input__error");
    private static final By AUTH_LINK = By.xpath(".//a[@href='/login']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Вводим имя при регистрации")
    public void enterName(String name) {
        driver.findElement(NAME_INPUT).sendKeys(name);
    }

    @Step("Вводим email при регистрации")
    public void enterEmail(String email) {
        driver.findElement(EMAIL_INPUT).sendKeys(email);
    }

    @Step("Вводим пароль при регистрации")
    public void enterPassword(String password) {
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
    }

    @Step("Нажимаем кнопку Зарегистрироваться")
    public void clickRegister() {
        driver.findElement(REGISTER_BUTTON).click();
    }

    @Step("Получаем текст ошибки при валидации пароля")
    public String getErrorText() {
        return driver.findElement(INPUT_ERROR_LABEL).getText();
    }

    public void waitFormIsLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(REGISTER_BUTTON));
    }

    public void waitErrorIsVisible() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(INPUT_ERROR_LABEL));
    }
    @Step("Клик по кнопке Вход")
    public void clickAuthLink() {
        driver.findElement(AUTH_LINK).click();
    }
}
