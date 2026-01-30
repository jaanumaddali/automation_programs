package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {
     private WebDriver driver;
     private final String url="https://www.saucedemo.com/";
     
     //locators
     private By username=By.id("user-name");
     private By password=By.id("password");
     private By loginbutton=By.id("login-button");
     private By errormessage=By.cssSelector("h3[data-test='error']");
     
     
     public loginpage(WebDriver driver) {
    	 this.driver=driver;
     }
     
     public void navigateto() {
    	 if(!driver.getCurrentUrl().equals(url))
    	 driver.get(url);
     }
     public String geterrormsg() {
    	 return driver.findElement(errormessage).getText();
     }
     
     public void login(String username1,String password1) throws InterruptedException {
    	 driver.findElement(username).sendKeys(username1);
    	 Thread.sleep(2000);
    	 driver.findElement(password).sendKeys(password1);
    	 Thread.sleep(2000);
    	 driver.findElement(loginbutton).click();
    	 Thread.sleep(2000);
     }
}
