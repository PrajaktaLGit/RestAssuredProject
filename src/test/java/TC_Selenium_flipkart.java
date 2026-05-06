import java.time.Duration;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_Selenium_flipkart {

	
	public static void main(String args[])
	{
		
		WebDriverManager.chromedriver().setup();

	//System.setProperty("webdriver.chrome.driver", "C:/Prajakta/chromedriver-win64/chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.flipkart.com/");
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//button//span[text()='Login']")
		));
	
	driver.findElement(By.xpath("//button//span[text()='Login']")).click();
	
	String name = "Prajakta";
	
	Set<Character> uniqueSet = new LinkedHashSet<>();
	//Set<Character> seenSet = new HashSet<>();
	
	char[] charr = name.toCharArray();
	Character.isLowerCase('a');
	Character.isUpperCase('A');
	Character.isDigit('1');
	Character.isLetter('a');
	Character.isWhitespace(' ');
	Character.isLetterOrDigit('a');
	String input1 =" cat dog cat";
	input1.split(" ");
	
	
	for(char ch : charr)
	{
	    uniqueSet.add(ch);
	    
	}
	 
	StringBuilder result = new StringBuilder();
	
	for(char c : uniqueSet)
	{
		
		result.append(c);
	}
	
	System.out.println("result is "+result);

}}
