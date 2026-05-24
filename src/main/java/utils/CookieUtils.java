package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

public class CookieUtils {

	public static void saveCookies(WebDriver driver, String filePath)
			throws Exception {

		FileOutputStream fileOut = new FileOutputStream(filePath);

		ObjectOutputStream out = new ObjectOutputStream(fileOut);

		out.writeObject(driver.manage().getCookies());

		out.close();
		fileOut.close();
	}

	@SuppressWarnings("unchecked")
	public static void loadCookies(WebDriver driver, String filePath)
			throws Exception {

		FileInputStream fileIn = new FileInputStream(filePath);

		ObjectInputStream in = new ObjectInputStream(fileIn);

		Set<Cookie> cookies = (Set<Cookie>) in.readObject();

		for (Cookie cookie : cookies) {

			driver.manage().addCookie(cookie);
		}

		in.close();
		fileIn.close();
	}
}