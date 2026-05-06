package selenuimPracticeTests;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class tc_08_SwitchToNewWindows {
	@Test
	public void switchToWindow() {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		
		String parentWindowHandle = driver.getWindowHandle();
		
		driver.findElement(By.id("newWindowBtn")).click();
		
		Object[] handlesArray =driver.getWindowHandles().toArray();
		String newWindowHandle = (String)handlesArray[1];
		driver.switchTo().window(newWindowHandle);
		
		WebElement link =driver.findElement(By.id("Header1_headerimg"));
		Assert.assertTrue(link.isDisplayed());
		
		driver.close();
		
		driver.switchTo().window(parentWindowHandle);
		//on parent page
		driver.findElement(By.id("newTabBtn")).click();
		
		Object[] windowHandlesarray =driver.getWindowHandles().toArray();
		
		String newTabHandle =(String) windowHandlesarray[1];
		driver.switchTo().window(newTabHandle);
		WebElement link1 =driver.findElement(By.id("Header1_headerimg"));
		Assert.assertTrue(link1.isDisplayed());
	}
	@Test
	public void multipleWindows() {
	WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		
		String parentWindow= driver.getWindowHandle();
		
		WebElement newWindowButton=driver.findElement(By.id("newWindowsBtn"));
		Actions actions = new Actions(driver);
		actions.moveToElement(newWindowButton).click().perform();
	 
		Set<String> set =  driver.getWindowHandles();
		List<String> list = new ArrayList<String>(set);
		
		driver.switchTo().window(list.get(1));
		
		WebElement titleElement =driver.findElement(By.className("post-title"));
		
		Assert.assertEquals(titleElement.getText(),"XPath Practice");
		
		driver.close();
		
		driver.switchTo().window(list.get(2));
		
       WebElement titleElement1 =driver.findElement(By.className("post-title"));
		
		Assert.assertEquals(titleElement1.getText(),"Basic Controls");
		
	}

}
