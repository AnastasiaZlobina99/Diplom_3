package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {

    private WebDriver driver;

    private static final By AUTH_BUTTON = By.xpath(".//button[text()='Войти в аккаунт']");
    private static final By ACCOUNT_LINK = By.xpath(".//a[@href='/account']");
    private static final By BURGER_CONSTRUCTOR = By.xpath(".//div[starts-with(@class, 'BurgerIngredients')]");
    private static final By MAKE_ORDER_BUTTON = By.xpath(".//button[text()='Оформить заказ']");
    public static final By BUNS_BUTTON = By.xpath(".//section[starts-with(@class, 'BurgerIngredients')]//span[text()='Булки']");
    public static final By SAUCES_BUTTON = By.xpath(".//section[starts-with(@class, 'BurgerIngredients')]//span[text()='Соусы']");
    public static final By FILLINGS_BUTTON = By.xpath(".//section[starts-with(@class, 'BurgerIngredients')]//span[text()='Начинки']");
    public static final By SELECTED_CONSTRUCTOR_SECTION = By.xpath(".//div[contains(@class, 'tab_tab_type_current')]");
    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажимаем на кнопку авторизации")
    public void clickAuth() {
        driver.findElement(AUTH_BUTTON).click();
    }

    @Step("Нажимаем на кнопку Личный Кабинет")
    public void clickAccount() {
        driver.findElement(ACCOUNT_LINK).click();
    }

    public void waitPageIsLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(BURGER_CONSTRUCTOR));
    }
    @Step("Проверяем отображение Конструктора")
    public boolean isConstructorVisible() {
        return driver.findElement(BURGER_CONSTRUCTOR).isDisplayed();
    }

    @Step("Проверяем отображение кнопки Оформить заказ")
    public boolean isOrderButtonVisible() {
        return driver.findElement(MAKE_ORDER_BUTTON).isDisplayed();
    }

    @Step("Клик по разделу Булки")
    public void clickBuns() {
        driver.findElement(BUNS_BUTTON).click();
    }

    @Step("Клик по разделу Соусы")
    public void clickSauces() {
        driver.findElement(SAUCES_BUTTON).click();
    }

    @Step("Клик по разделу Начинки")
    public void clickFillings() {
        driver.findElement(FILLINGS_BUTTON).click();
    }

    @Step("Проверка выбранного раздела")
    public boolean isSectionSelected(String section) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(SELECTED_CONSTRUCTOR_SECTION, section));

    };

}
