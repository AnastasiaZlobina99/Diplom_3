import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverFactory {
    public static WebDriver create(String browser) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--start-maximized", "--disable-notifications");
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        switch (browser.toLowerCase()) {
            case "chrome":
                return createChromeDriver(options);
            case "yandex":
                return createYandexDriver(options);
            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }
    }

    private static WebDriver createChromeDriver(ChromeOptions options) {
        //System.setProperty("webdriver.chrome.driver", System.getenv("C:\\WebDriver\\chromedriver.exe"));
        System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\chromedriver.exe");
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver(ChromeOptions options) {
       /* System.setProperty("webdriver.chrome.driver",
                        System.getenv("C:\\WebDriver\\chromedriver.exe"));
        options.setBinary(System.getenv("C:\\Users\\79082\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe"));*/
        System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\yandex\\chromedriver.exe");
        options.setBinary("C:\\Users\\79082\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
        return new ChromeDriver(options);
    }
}