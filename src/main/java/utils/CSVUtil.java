package utils;

import com.opencsv.CSVReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CSVUtil {
  public static List<String[]> read(String resourceName) {
    try (CSVReader reader = new CSVReader(
        new InputStreamReader(CSVUtil.class.getClassLoader().getResourceAsStream(resourceName)))) {
      List<String[]> rows = new ArrayList<>();
      String[] next;
      while ((next = reader.readNext()) != null) rows.add(next);
      return rows;
    } catch (Exception e) {
      throw new RuntimeException("Failed to read CSV: " + resourceName, e);
    }
  }
}