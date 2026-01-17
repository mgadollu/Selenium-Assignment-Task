package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_AutomateFacebookLogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver strBrowser=new ChromeDriver();
		strBrowser.get("https://www.facebook.com");
		strBrowser.manage().window().maximize();
		
		strBrowser.findElement(By.id("email")).sendKeys("testleaf.2023@gmail.com");
		
		strBrowser.findElement(By.id("pass")).sendKeys("Tuna@321");
		
		strBrowser.findElement(By.name("login")).click();
	}

}
