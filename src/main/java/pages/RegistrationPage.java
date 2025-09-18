package pages;

import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

  private By userNameBy = By.id("username");
  private By passwordBy = By.className("pass");
  private By confirmPasswordBy = By.className("confirmPass");
  private By ageBy = By.cssSelector("input[@title='age']");
  private By emailBy = By.xpath("//*[contains(@data-test-id, 'email')]");
  private By submitButtonBy = By.xpath("//*[text()='Submit']");
  private By successMessageBy = By.xpath("/*[text()='Success Message']");
  private By errorMessageBy = By.xpath("/*[text()='Error Message']");

  public RegistrationPage(WebDriver driver) {
    super(driver);
  }

  public void register(Map<String, String> userDetails) {
    webdriverHelper.sendKeys(userNameBy, "UserName Field", userDetails.get("username"));
    webdriverHelper.sendKeys(passwordBy, "passwordBy Field", userDetails.get("password"));
    webdriverHelper.sendKeys(
        confirmPasswordBy, "confirmPasswordBy Field", userDetails.get("password"));
    webdriverHelper.sendKeys(ageBy, "Age Field", userDetails.get("age"));
    webdriverHelper.sendKeys(emailBy, "Email Field", userDetails.get("email"));
    webdriverHelper.click(submitButtonBy, "submitButtonBy Field");
  }

  public void verifySuccessMessage() {
    webdriverHelper.waitForElementToVisible(successMessageBy, "Success Message");
  }

  public void verifyErrorMessage() {
    webdriverHelper.waitForElementToVisible(errorMessageBy, "Error Message");
  }
}
