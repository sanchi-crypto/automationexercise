package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SignupPage {
	
	  WebDriver driver;

	    By nameField = By.xpath("//input[@data-qa='signup-name']");
	    By emailField = By.xpath("//input[@data-qa='signup-email']");
	    By signupBtn = By.xpath("//button[@data-qa='signup-button']");
	    By errorMsg = By.xpath("//*[contains(text(),'Email Address already exist')]");

	    public SignupPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void signup(String name, String email) {
	        driver.findElement(nameField).clear();
	        driver.findElement(nameField).sendKeys(name);

	        driver.findElement(emailField).clear();
	        driver.findElement(emailField).sendKeys(email);

	        driver.findElement(signupBtn).click();
	    }

	    public void clickSignupButtonOnly() {
	        driver.findElement(signupBtn).click();
	    }
	}