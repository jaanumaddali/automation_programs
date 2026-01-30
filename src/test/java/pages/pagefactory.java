package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pagefactory {
	 private WebDriver driver;
     private final String url="https://www.saucedemo.com/";
     
     @FindBy(id="user-name")
     private WebElement username;
     
     @FindBy(id="password")
     private WebElement password;
     
     @FindBy(id="login-button")
     private WebElement loginbutton;
     
     @FindBy(id="h3[data-test='error']")
     private By errormessage;
     
     public pagefactory(WebDriver driver) {
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
     }
     public void navigateto() {
    	 if(!driver.getCurrentUrl().equals(url))
    	 driver.get(url);
     }
     public String geterrormsg() {
    	 return driver.findElement(errormessage).getText();
     }
     
     public void login(String username1,String password1) throws InterruptedException {
    	 username.sendKeys(username1);
    	 Thread.sleep(2000);
    	password.sendKeys(password1);
    	 Thread.sleep(2000);
    	loginbutton.click();
    	 Thread.sleep(2000);
    	 
     }
}

