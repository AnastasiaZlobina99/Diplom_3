package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private WebDriver driver;
    private static By EXIT_BUTTON = By.xpath(".//button[text()='Выход']");
    private static By CONSTRUCTOR_LINK = By.xpath(".//p[text()='Конструктор']");
    private static By LOGO_LINK = By.xpath(".//div[starts-with(@class, 'AppHeader_header')]/a[@href='/']");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажимаем на кнопку Выход")
    public void clickExit() {
        driver.findElement(EXIT_BUTTON).click();
    }

    @Step("Нажимаем на логотип")
    public void clickLogo() {
        driver.findElement(LOGO_LINK).click();
    }

    @Step("Нажимаем на кнопку Конструктор")
    public void clickConstructor() {
        driver.findElement(CONSTRUCTOR_LINK).click();
    }

    public void waitFormIsLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(EXIT_BUTTON));
    }
}
