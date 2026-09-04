package pages;

import org.openqa.selenium.By;

import utils.DriverManager;

public class LoginPage extends BasePage {
  private final By username = By.id("user-name");
  private final By password = By.id("password");
  private final By loginBtn = By.id("login-button");
  private final By error = By.cssSelector("h3[data-test='error']");

  public void open(String baseUrl) {
	  DriverManager.getDriver().get(baseUrl);
	  }

  public void login(String user, String pass) {
    type(username, user);
    type(password, pass);
    click(loginBtn);
  }

  public boolean hasError() {
	  return !DriverManager.getDriver().findElements(error).isEmpty();
  }
}