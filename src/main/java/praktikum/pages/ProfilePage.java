package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private WebDriver driver;
    private static final Duration DEFAULT_WAIT_TIMEOUT = Duration.ofSeconds(5);

    private static By exitButton = By.xpath(".//button[text()='Выход']");
    private static By constructorLink = By.xpath(".//p[text()='Конструктор']");
    private static By logoLink = By.xpath(".//div[starts-with(@class, 'AppHeader_header')]/a[@href='/']");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажимаем на кнопку Выход")
    public void clickExit() {
        driver.findElement(exitButton).click();
    }

    @Step("Нажимаем на логотип")
    public void clickLogo() {
        driver.findElement(logoLink).click();
    }

    @Step("Нажимаем на кнопку Конструктор")
    public void clickConstructor() {
        driver.findElement(constructorLink).click();
    }

    public void waitFormIsLoad() {
        new WebDriverWait(driver, DEFAULT_WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(exitButton));
    }
}
