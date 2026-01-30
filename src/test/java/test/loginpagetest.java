package test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.loginpage;
public class loginpagetest {
 
     public static void main(String[] args) throws InterruptedException {
    	   WebDriver driver;
    	   loginpage Loginpage;
    	   
           driver=new ChromeDriver();
           Loginpage=new loginpage(driver);
           Thread.sleep(2000);
           
           Loginpage.navigateto();
           Thread.sleep(2000);
           Loginpage.login("standard_user", "secret_sauce");
           Thread.sleep(2000);
           
           Loginpage.navigateto();
           Loginpage.login("invalid_user", "wrong_password");
           Thread.sleep(2000);
           
           System.out.println(Loginpage.geterrormsg());
           
           driver.quit();
     }
}
