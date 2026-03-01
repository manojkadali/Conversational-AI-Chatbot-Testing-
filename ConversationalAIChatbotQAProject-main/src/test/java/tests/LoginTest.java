package tests;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import base.BaseTest;

public class LoginTest extends BaseTest {
	@Test
	public void verifyLoginPageTitle() {
		driver.get("https://bot.frontapp.com/");
		String expectedTitle = "Front";
		String actualTitle = driver.getTitle();
		System.out.println("Page Title: " + actualTitle);
		assertEquals("Page title should match the expected value", expectedTitle, actualTitle);
	}
}
