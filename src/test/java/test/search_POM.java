package test;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.search;

public class search_POM {
   static WebDriver driver;
   public static void main(String[] args) throws InterruptedException {
	   search();
	   driver.quit();
   }
   
   public static void search() throws InterruptedException 
   {
	   driver=new ChromeDriver();
	   driver.get("https://www.google.com");
	   driver.manage().window().maximize();
	   
	   
	   
	  pages. search.textbox_search(driver).sendKeys("India");
	  Thread.sleep(2000);
	   pages.search.textbox_search(driver).sendKeys(Keys.ENTER);
	   Thread.sleep(2000);
   }
}
