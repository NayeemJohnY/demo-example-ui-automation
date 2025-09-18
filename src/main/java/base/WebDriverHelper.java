package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverHelper {

    private WebDriver driver;
    private WebDriverWait wait;

    public WebDriverHelper(WebDriver driver, long timeout){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }


    public WebElement getElement(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    public void sendKeys(By locator, String elementName, String keysToSend){
        WebElement element = getElement(locator);
        element.sendKeys(keysToSend);
    }

    public void click(By locator, String elementName){
        WebElement element = getElement(locator);
        element.click();
    }

    public void waitForElementToVisible(By locator, String elementName){
       wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
