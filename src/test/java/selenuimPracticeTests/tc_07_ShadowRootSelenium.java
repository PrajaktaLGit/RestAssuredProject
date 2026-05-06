package selenuimPracticeTests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tc_07_ShadowRootSelenium {
	//Shadow root access in Selenium4 using shadow root
	@Test
	void shadowRootFindingSel4() {
		
	
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://books-pwakit.appspot.com/");
		
		//Get shadow host- the element just above #shadow-root (open)
		
		WebElement shadowHost=driver.findElement(By.xpath("//book-app"));
		//Get shadow Root
		SearchContext shadowRoot=shadowHost.getShadowRoot();
		
		WebElement inputEle= shadowRoot.findElement(By.cssSelector("input#input"));
		
		inputEle.sendKeys("Selenium");
		
		inputEle.sendKeys(Keys.ENTER);
		
		
		
	}
	//Shadow root access in Selenium 3 and 4 using JS executor
		@Test
		void shadowRootFindingSel3() {
			
		
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			driver.get("https://books-pwakit.appspot.com/");
			
			//Get shadow host- the element just above #shadow-root (open)
			
			WebElement shadowHost=driver.findElement(By.xpath("//book-app"));
			
			//Get shadow Root
			JavascriptExecutor js = (JavascriptExecutor) driver;
			
			SearchContext shadowRoot= (SearchContext)js.executeScript("return arguments[0].shadowRoot", shadowHost);
			
			

			// find element inside shadow DOM
			WebElement inputEle= shadowRoot.findElement(By.cssSelector("input#input"));
			
			
			inputEle.sendKeys("Playwright");
			
			inputEle.sendKeys(Keys.ENTER);
			
			
			
		}
}
