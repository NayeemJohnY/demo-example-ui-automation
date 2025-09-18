package tests;

import base.WebDriverManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

  private static List<Map<String, Long>> executionTime = new ArrayList<>();
  protected WebDriver driver;
  public static final String URL = "https://test-app.example.com/register";

  @BeforeMethod
  public void setUp() {
    driver = WebDriverManager.getDriver("chrome", false);
    driver.get(URL);
  }

  @AfterMethod
  public void teardown(ITestResult result) {

    long duration = result.getEndMillis() - result.getStartMillis();
    executionTime.add(Map.of(result.getMethod().getMethodName(), duration));
    System.out.println(executionTime);
    if (driver != null) {
      driver.quit();
    }

  }
}
