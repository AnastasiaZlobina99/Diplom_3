package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {
    private WebDriver driver;
    private final By authLink = By.xpath(".//a[@href='/login']");
    private static final Duration DEFAULT_WAIT_TIMEOUT = Duration.ofSeconds(5);

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }


    public void waitFormIsLoad() {
        new WebDriverWait(driver, DEFAULT_WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(authLink));
    }

    @Step("Клик по кнопке Вход")
    public void clickAuthLink() {
        driver.findElement(authLink).click();
    }

}
