package utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	public Properties initializeProperties() {

		Properties prop = new Properties();
		File proFile = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\config\\config.properties");

		try {
			FileInputStream FIS = new FileInputStream(proFile);
			prop.load(FIS);
		} catch (Throwable e) {
			e.printStackTrace();
		}
		
		return prop;

	}

}
