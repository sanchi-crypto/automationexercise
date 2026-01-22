package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import config.ConfigReader;

public class HomePage {
	WebDriver driver;
	By signupLoginBtn=By.xpath("//a[contains(text(),' Signup / Login')]");
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	public void open() {
		driver.get(ConfigReader.get("url"));
	}
	public void clickSignupLogin() {
		driver.findElement(signupLoginBtn).click();
		
		
	}
	public boolean isLogoutVisible() {
		// TODO Auto-generated method stub
		return driver.findElement(By.xpath("//a[contains(text(),'Logout')]")).isDisplayed();
	}

}
