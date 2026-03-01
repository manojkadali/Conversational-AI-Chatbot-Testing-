package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import org.json.JSONObject;
import org.junit.Test;

public class APIResponseTest {
	@Test
	public void verifyChatbotAPIResponse() throws Exception {
		URL url = new URL("https://api.chucknorris.io/jokes/random");
		HttpURLConnection conn = (HttpURLConnection) url.openConnection();
		conn.setRequestMethod("GET");
		
		int statusCode = conn.getResponseCode();
		System.out.println("Response Code: " + statusCode);
		assertEquals("Expected HTTP 200 OK response", 200, statusCode);
		
		Scanner sc = new Scanner(System.in);
		StringBuilder jsonText = new StringBuilder();
		while(sc.hasNext()) {
			jsonText.append(sc.nextLine());
		}
		sc.close();
		
		JSONObject response = new JSONObject(jsonText.toString());
		System.out.println("Full API Response: " + response);
		
		assertTrue("Response should contain 'id'", response.has("id"));
		assertTrue("Response should contain 'value'", response.has("value"));
		
		String joke = response.getString("value");
		assertNotNull("Joke text should not be null", joke);
		assertFalse("Joke text should not be empty", joke.trim().isEmpty());
		System.out.println("API Response validation passed!");
	}
}
