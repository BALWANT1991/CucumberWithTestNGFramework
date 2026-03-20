package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.InventoryPage;
import pages.LoginPage;
import utils.CSVUtil;
import config.ConfigLoader;

import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

public class LoginSteps {
	private final LoginPage loginPage = new LoginPage();
	private final InventoryPage inventoryPage = new InventoryPage();
	private Iterator<String[]> csvIterator;
	private String[] currentRow;
	private static final Logger log = Logger.getLogger(LoginSteps.class.getName());

	@Given("I am on the login page")
	public void i_am_on_login_page() {
		loginPage.open(ConfigLoader.get("baseUrl"));
	}

	@When("I login with {string} and {string}")
	public void i_login_with_and(String user, String pass) {
		if (user.startsWith("<csv:") || pass.startsWith("<csv:")) {
			if (csvIterator == null) {
				List<String[]> rows = CSVUtil.read("testdata.csv");
				csvIterator = rows.stream().skip(1).iterator(); // skip header
			}

			while (csvIterator.hasNext()) {
				currentRow = csvIterator.next();
				if (currentRow.length >= 3) {
					user = currentRow[0];
					pass = currentRow[1];
					break;
				} else {
					log.warning("Skipping malformed CSV row: " + String.join(",", currentRow));
				}
			}
		}

		loginPage.login(user, pass);
	}

	@Then("I should see {string} login result")
	public void i_should_see_login_result(String validStr) {
		boolean expectedValid = resolveValid(validStr);
		boolean actualValid = !loginPage.hasError() && inventoryPage.isLoaded();
		Assert.assertEquals(actualValid, expectedValid, "Login validity mismatch");
	}

	private boolean resolveValid(String validStr) {
		if (validStr.startsWith("<csv:")) {
			if (currentRow != null && currentRow.length >= 3) {
				return Boolean.parseBoolean(currentRow[2]);
			} else {
				log.warning("Missing 'valid' column in current CSV row");
				return false;
			}
		}
		return Boolean.parseBoolean(validStr);
	}
}