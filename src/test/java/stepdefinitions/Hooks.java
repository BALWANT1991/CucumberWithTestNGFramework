package stepdefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import utils.*;
import config.ConfigLoader;

public class Hooks {
  private static final Logger log = LogManager.getLogger(Hooks.class);
  private static ExtentReports extent;
  private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

  @BeforeAll
  public static void beforeAll() {
    extent = ExtentManager.getInstance();
  }

  @Before
  public void beforeScenario(Scenario scenario) {
    WebDriver driver = WebDriverFactory.create(ConfigLoader.get("browser"));
    DriverManager.setDriver(driver);
    test.set(extent.createTest(scenario.getName()));
    log.info("Starting scenario: {}", scenario.getName());
  }

  @After
  public void afterScenario(Scenario scenario) {
    WebDriver driver = DriverManager.getDriver();
    if (scenario.isFailed()) {
      String path = ScreenshotUtil.capture(driver, scenario.getName().replaceAll("\\s+", "_"));
      test.get().fail("Scenario failed. Screenshot: " + path);
      log.error("Scenario failed: {}", scenario.getName());
    } else {
      test.get().pass("Scenario passed");
      log.info("Scenario passed: {}", scenario.getName());
    }
    DriverManager.unload();
  }

  @AfterAll
  public static void afterAll() {
    extent.flush();
  }

  public static ExtentTest currentTest() { return test.get(); }
}