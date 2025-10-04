package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleXPathIsDisplayIsEnableIsSelected 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		WebElement e1 =  driver.findElement(By.xpath("//textarea[@name=\"q\"]"));
		boolean b1 =  e1.isDisplayed();
		System.out.println(b1);
		boolean b2 = e1.isEnabled();
		System.out.println(b1);
		boolean b3 = e1.isSelected();
		System.out.println(b3);
		if(b1 && b2)
		{
			e1.sendKeys("India"+Keys.ENTER);
		}
	}
}
