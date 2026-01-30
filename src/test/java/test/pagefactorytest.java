package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import pages.pagefactory;

public class pagefactorytest {
	 
	     public static void main(String[] args) throws InterruptedException {
	    	   WebDriver driver;
	    	   pagefactory p;
	    	   
	           driver=new ChromeDriver();
	           p=new pagefactory(driver);
	           Thread.sleep(2000);
	           
	           p.navigateto();
	           Thread.sleep(2000);
	           p.login("standard_user", "secret_sauce");
	           Thread.sleep(2000);
	           
	           p.navigateto();
	           p.login("invalid_user", "wrong_password");
	           Thread.sleep(2000);
	           
	           System.out.println(p.geterrormsg());
	           
	           driver.quit();
	     }
	}


