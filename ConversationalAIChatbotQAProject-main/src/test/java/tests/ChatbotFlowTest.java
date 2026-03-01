package tests;

import static org.junit.Assert.assertEquals;

import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;

public class ChatbotFlowTest extends BaseTest {
	@Test
	public void testChatbotResponseToGreeting() {
		driver.get("https://bot.frontapp.com/");		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
		
		WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("textarea")));
		inputBox.sendKeys("Hi");
		inputBox.submit();
		
		WebElement botReply = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".msg.bot .text")));
		
		String replyText = botReply.getText();
		System.out.println("Bot Reply: " + replyText);
		
		assertEquals("Bot should reply to greeting", replyText.toLowerCase().contains("hi") || replyText.toLowerCase().contains("hello") || replyText.toLowerCase().contains("how"));
	}
}
