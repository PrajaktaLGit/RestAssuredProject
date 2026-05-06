package selenuimPracticeTests;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tc_04_BrokenLinks {
	@Test
	void brokenLinks() {
		
	
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//get all links
		List<WebElement> linkList = driver.findElements(By.xpath("//a"));
		
		for(WebElement link : linkList)
		{
			
			String url = link.getAttribute("href");
			
			  if (url == null || url.isEmpty()) {
	                System.out.println("URL is empty");
	                continue;
	            }
			  try {
				  
				  URL linkUrl = new URL(url);
				  HttpURLConnection conn = (HttpURLConnection) linkUrl.openConnection();

	                conn.setConnectTimeout(5000);
	                conn.connect();

	                int statusCode = conn.getResponseCode();

	                if (statusCode >= 400) {
	                    System.out.println(url + " → Broken Link (" + statusCode + ")");
	                } else {
	                    System.out.println(url + " → Valid Link (" + statusCode + ")");
	                }
			  }
			  catch (Exception e) {
	                System.out.println(url + " → Error: " + e.getMessage());
	            }

		}
		
	}

}
