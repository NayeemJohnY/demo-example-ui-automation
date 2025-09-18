package pages;

import org.openqa.selenium.WebDriver;

import base.WebDriverHelper;

public abstract class BasePage {
        protected WebDriver driver;
        protected WebDriverHelper webdriverHelper;

        public BasePage(WebDriver driver){
            this.driver = driver;
            this.webdriverHelper = new WebDriverHelper(driver, 60);
        }
}
