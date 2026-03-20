package pages;

import org.openqa.selenium.By;

public class InventoryPage extends BasePage {
  private final By inventoryContainer = By.id("inventory_container");
  public boolean isLoaded() { return waitVisible(inventoryContainer).isDisplayed(); }
}