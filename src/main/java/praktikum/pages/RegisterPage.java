package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;
    private static final Duration DEFAULT_WAIT_TIMEOUT = Duration.ofSeconds(5);


    private  final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private  final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private  final By passwordInput = By.xpath(".//input[@name='Пароль']");
    private  final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private  final By inputErrorLabel = By.className("input__error");
    private  final By authLink = By.xpath(".//a[@href='/login']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Вводим имя при регистрации")
    public void enterName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    @Step("Вводим email при регистрации")
    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step("Вводим пароль при регистрации")
    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Нажимаем кнопку Зарегистрироваться")
    public void clickRegister() {
        driver.findElement(registerButton).click();
    }

    @Step("Получаем текст ошибки при валидации пароля")
    public String getErrorText() {
        return driver.findElement(inputErrorLabel).getText();
    }

    public void waitFormIsLoad() {
        new WebDriverWait(driver, DEFAULT_WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(registerButton));
    }

    public void waitErrorIsVisible() {
        new WebDriverWait(driver, DEFAULT_WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(inputErrorLabel));
    }
    @Step("Клик по кнопке Вход")
    public void clickAuthLink() {
        driver.findElement(authLink).click();
    }
}
