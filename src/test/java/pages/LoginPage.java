package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	WebDriver driver;
	
By email=By.name("email");
By password=By.name("password");
By loginbtn=By.xpath("//button[@class='btn btn-default' and text()='Login']");

public LoginPage(WebDriver driver) {
	this.driver=driver;
}
public void login(String mail,String pass) {
	driver.findElement(email).sendKeys(mail);
	driver.findElement(password).sendKeys(pass);
	driver.findElement(loginbtn).click();
}
public void clickLoginButtonOnly() {
	((WebElement) loginbtn).click();
	
}

}
