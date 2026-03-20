package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {
	private static final Properties props = new Properties();

	static {
		try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream("config.properties")) {
			props.load(is);
		} catch (Exception e) {
			throw new RuntimeException("Failed to load config.properties", e);
		}
	}

	public static String get(String key) {
		return props.getProperty(key);
	}

	public static int getInt(String key) {
		return Integer.parseInt(props.getProperty(key));
	}
}