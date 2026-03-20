package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import utils.DriverManager;
import config.ConfigLoader;

public class BasePage {
  protected WebDriver driver;
  protected WebDriverWait wait;


  public BasePage() {
    this.driver = DriverManager.getDriver();
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigLoader.getInt("explicitWait")));

  }

  protected WebElement waitVisible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected void click(By locator) { waitVisible(locator).click(); }
  protected void type(By locator, String text) {
    WebElement el = waitVisible(locator);
    el.clear();
    el.sendKeys(text);
  }
}