package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import config.ConfigLoader;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
  public static String capture(WebDriver driver, String name) {
    try {
      File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
      String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
      String path = ConfigLoader.get("screenshotsDir") + "/" + name + "_" + timestamp + ".png";
      File dest = new File(path);
      dest.getParentFile().mkdirs();
      FileUtils.copyFile(src, dest);
      return path;
    } catch (Exception e) {
      return null;
    }
  }
}