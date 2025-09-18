package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class WebDriverManager {

  private static WebDriver driver;

  public static WebDriver getDriver(String browser, boolean headless) {

    switch (browser) {
      case "chrome":
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        if (headless) {
          chromeOptions.addArguments("--headless=new");
        }
        driver = new ChromeDriver(chromeOptions);
        break;

      case "firefox":
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--start-maximized");
        if (headless) {
          firefoxOptions.addArguments("--headless");
        }
        driver = new FirefoxDriver(firefoxOptions);
        break;

      default:
        throw new IllegalArgumentException("Invalid Browser" + browser);
    }
    return driver;
  }
}
