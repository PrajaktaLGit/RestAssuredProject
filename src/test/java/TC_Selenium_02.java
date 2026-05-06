	import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;
public class TC_Selenium_02 {
	
	public static void main(String args[])
	{
		WebDriverManager.chromedriver().setup();
		
		WebDriverManager.firefoxdriver().setup();

	//System.setProperty("webdriver.chrome.driver", "C:/Prajakta/chromedriver-win64/chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.flipkart.com/");
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//label[text()='Enter Email/Mobile number']/preceding-sibling::input")
		));
	
	WebElement inputEmail = driver.findElement(By.xpath("//label[text()='Enter Email/Mobile number']/preceding-sibling::input"));

	inputEmail.sendKeys("Prajakta.l@outlook.com");
		
	List<WebElement> buttons = driver.findElements(By.tagName("button"));
	
		for(WebElement btn :buttons)
			
		{
			if(btn.getText().equals("Request OTP"))
			{
				
				btn.click();
			}
			
			
		}
	}
	
	//label[text()='Enter Email/Mobile number']/preceding-sibling::input
}
