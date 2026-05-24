package utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;

//public class TabSwitch extends TestBase{

public class TabSwitch extends TestBase {

	public static void tabswitch() throws InterruptedException {
		String mainWindowHandle = driver.getWindowHandle();
		System.out.println(mainWindowHandle);
		Set<String> allWindowHandles = driver.getWindowHandles();
		Iterator<String> iterator = allWindowHandles.iterator();

		while (iterator.hasNext()) {
			String ChildWindow = iterator.next();
			if (!mainWindowHandle.equalsIgnoreCase(ChildWindow)) {
				driver.switchTo().window(ChildWindow);
				Thread.sleep(2000);
			}
		}

		System.out.println("Title of the new window: " + driver.getTitle());
		driver.switchTo().window(mainWindowHandle);
	}

	public static boolean switchToNewTabIfAvailable(WebDriver driver, String parentHandle) {
		if (waitForAdditionalWindow(driver)) {
			for (String handle : driver.getWindowHandles()) {
				if (!handle.equals(parentHandle)) {
					driver.switchTo().window(handle);
					return true;
				}
			}
		}
		return false;
	}

	public static void tabswitchchild() throws InterruptedException {
		String mainWindowHandle = driver.getWindowHandle();
		System.out.println(mainWindowHandle);
		Set<String> allWindowHandles = driver.getWindowHandles();
		Iterator<String> iterator = allWindowHandles.iterator();

		while (iterator.hasNext()) {
			String ChildWindow = iterator.next();
			if (!mainWindowHandle.equalsIgnoreCase(ChildWindow)) {
				driver.switchTo().window(ChildWindow);
				System.out.println("tabswitchchild landing url : " + driver.getCurrentUrl());
				Thread.sleep(2000);
			}
		}

		// ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		// driver.switchTo().window(tabs.get(1));

	}

	// Store the main window handle
	private static String mainWindowHandle;

	// Call this at the start of your test to remember the main window
	public static void setMainWindowHandle() {
		mainWindowHandle = driver.getWindowHandle();
		System.out.println("Main window handle saved: " + mainWindowHandle);
	}

	public static void switchToMainWindow() {
		if (mainWindowHandle != null) {
			driver.switchTo().window(mainWindowHandle);
			System.out.println("Switched back to main window: " + driver.getTitle());
		} else {
			System.out.println("Main window handle not set. Call setMainWindowHandle() first.");
		}
	}

	public static void switchToChildTab() throws InterruptedException {
		Set<String> allWindowHandles = driver.getWindowHandles();
		for (String handle : allWindowHandles) {
			if (!handle.equals(mainWindowHandle)) {
				driver.switchTo().window(handle);
				Thread.sleep(1000);
				System.out.println("Switched to child tab: " + driver.getTitle());
				return;
			}
		}
		System.out.println("No child tab found.");
	}

	private static boolean waitForAdditionalWindow(WebDriver driver) {
		new WebDriverWait(driver, Duration.ofSeconds(5)).until(d -> d != null && d.getWindowHandles().size() > 1);
		return true;
	}

	public static void closeCurrentTabAndSwitchBack() {
		String parent = driver.getWindowHandles().iterator().next();
		driver.close();
		driver.switchTo().window(parent);
	}

	public static void switchToLatestTab() {

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		driver.switchTo().window(tabs.get(tabs.size() - 1));

		System.out.println("Switched to latest tab: " + driver.getCurrentUrl());
	}
	
	public static void switchToChildTabs() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(d -> driver.getWindowHandles().size() > 1);

		Set<String> allWindowHandles = driver.getWindowHandles();

		for (String handle : allWindowHandles) {

			if (!handle.equals(mainWindowHandle)) {

				driver.switchTo().window(handle);

				System.out.println("Switched to child tab: " + driver.getTitle());

				return;
			}
		}
	}

}
