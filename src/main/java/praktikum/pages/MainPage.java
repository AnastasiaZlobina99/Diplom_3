package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {

    private WebDriver driver;
    private static final Duration DEFAULT_WAIT_TIMEOUT = Duration.ofSeconds(5);

    private final By authButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By accountLink = By.xpath(".//a[@href='/account']");
    private final By burgerConstructor = By.xpath(".//div[starts-with(@class, 'BurgerIngredients')]");
    private final By makeOrderButton = By.xpath(".//button[text()='Оформить заказ']");
    private final By bunsButton = By.xpath(".//section[starts-with(@class, 'BurgerIngredients')]//span[text()='Булки']");
    private final By saucesButton = By.xpath(".//section[starts-with(@class, 'BurgerIngredients')]//span[text()='Соусы']");
    private final By fillingsButton = By.xpath(".//section[starts-with(@class, 'BurgerIngredients')]//span[text()='Начинки']");
    private final By selectedConstructorSection = By.xpath(".//div[contains(@class, 'tab_tab_type_current')]");
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажимаем на кнопку авторизации")
    public void clickAuth() {
        driver.findElement(authButton).click();
    }

    @Step("Нажимаем на кнопку Личный Кабинет")
    public void clickAccount() {
        driver.findElement(accountLink).click();
    }

    public void waitPageIsLoad() {
        new WebDriverWait(driver, DEFAULT_WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(burgerConstructor));
    }
    @Step("Проверяем отображение Конструктора")
    public boolean isConstructorVisible() {
        return driver.findElement(burgerConstructor).isDisplayed();
    }

    @Step("Проверяем отображение кнопки Оформить заказ")
    public boolean isOrderButtonVisible() {
        return driver.findElement(makeOrderButton).isDisplayed();
    }

    @Step("Клик по разделу Булки")
    public void clickBuns() {
        driver.findElement(bunsButton).click();
    }

    @Step("Клик по разделу Соусы")
    public void clickSauces() {
        driver.findElement(saucesButton).click();
    }

    @Step("Клик по разделу Начинки")
    public void clickFillings() {
        driver.findElement(fillingsButton).click();
    }

    @Step("Проверка выбранного раздела")
    public boolean isSectionSelected(String section) {
        WebDriverWait wait = new WebDriverWait(driver, DEFAULT_WAIT_TIMEOUT);
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(selectedConstructorSection, section));

    };

}
