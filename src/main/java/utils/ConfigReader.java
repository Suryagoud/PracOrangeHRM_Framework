package utils;

import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;

public class ConfigReader {
	private static final Logger log = Log.getLogger(ConfigReader.class);
	
	private static Properties properties = new Properties();
	
	static {
		loadProperties("Config/config.properties");
	}
	
	private static void loadProperties(String fileName){
		try(InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream(fileName)){
			if(inputStream == null) {
				throw new RuntimeException("Failed to find "+fileName+" in resources"); 
			}
			properties.load(inputStream);
			log.info("Properties loaded into "+ConfigReader.class.getName());
		}catch (Exception e) {
			throw new RuntimeException("Failed to load "+fileName, e);
		}
	}
	
	public static String get(String key){
		String value = System.getProperty(key);
		
		if(value != null) {
			return value;
		}
		
		value = properties.getProperty(key);
		
		if(value == null) {
			log.error("Property not found: " + key, new RuntimeException("Property not found: " + key));
			throw new RuntimeException("Property not found: " + key);
		}
		log.info("Property retrieved: "+value);
		return value;
	}
	
	// Convenience methods (optional)
		public static String getBrowser() {
			log.info("Retrieved the browser: "+get("browser"));
			return get("browser");
		}
		
		public static String getBaseUrl() {
			log.info("Retrieved the url: "+get("url"));
			return get("url");
		}
}
