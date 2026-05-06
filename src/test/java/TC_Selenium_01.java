	import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;
public class TC_Selenium_01 {
	public static void main(String args[]) {
		WebDriverManager.chromedriver().setup();

		//System.setProperty("webdriver.chrome.driver", "C:/Prajakta/chromedriver-win64/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.geeksforgeeks.org/");
		String pageTitle = driver.getTitle();
		 System.out.println("Page Title: " + pageTitle);
		 //explicit wait
		  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		  
		  //implicit wait
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  wait.until(ExpectedConditions.titleContains("GeeksforGeeks"));

		  WebElement inputField= driver.findElement(By.xpath("//input[contains(@class,'HomePageSearchContainer')]"));
		  wait.until(ExpectedConditions.visibilityOfElementLocated(
				  By.xpath("//input[contains(@class,'HomePageSearchContainer')]")));
		  
		  
		  
		  inputField.sendKeys("Selenium ");
		  inputField.sendKeys(Keys.ENTER);
		  
		 //driver.quit();
	}
	

}

 
