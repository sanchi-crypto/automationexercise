package steps;

import driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;

public class AuthenticationSteps {

    WebDriver driver;
    HomePage homePage;
    LoginPage loginPage;
    SignupPage signupPage;

    // ---------------- Hooks ----------------

    @Before
    public void setUp() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        signupPage = new SignupPage(driver);
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    // ---------------- Background Steps ----------------

    @Given("user opens the website")
    public void user_opens_the_website() {
        homePage.open();
    }

    @And("user navigates to signup page")
    public void user_navigates_to_signup_page() {
        homePage.clickSignupLogin();
    }

    // ---------------- Signup Steps ----------------

    @When("user enters valid signup name and email")
    public void user_enters_valid_signup_name_and_email() {
        String email = "test" + System.currentTimeMillis() + "@mail.com";
        signupPage.signup("TestUser", email);
    }

    @Then("signup account information page should be displayed")
    public void signup_account_information_page_should_be_displayed() {
        Assert.assertTrue(driver.getTitle().contains("Enter Account Information"),
                "Signup account information page not displayed");
    }

    @When("user enters existing signup email")
    public void user_enters_existing_signup_email() {
        signupPage.signup("TestUser", "existing@mail.com");
    }

    @When("user clicks signup without entering data")
    public void user_clicks_signup_without_entering_data() {
        signupPage.clickSignupButtonOnly();
    }

    // ---------------- Login Steps ----------------

    @When("user enters valid login email and password")
    public void user_enters_valid_login_email_and_password() {
        loginPage.login("valid@mail.com", "valid123");
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        Assert.assertTrue(homePage.isLogoutVisible(),
                "User not logged in successfully");
    }

    @When("user enters valid email and invalid password")
    public void user_enters_valid_email_and_invalid_password() {
        loginPage.login("valid@mail.com", "wrong123");
    }

    @When("user enters unregistered email and password")
    public void user_enters_unregistered_email_and_password() {
        loginPage.login("unknown" + System.currentTimeMillis() + "@mail.com", "test123");
    }

    @When("user clicks login without entering credentials")
    public void user_clicks_login_without_entering_credentials() {
        loginPage.clickLoginButtonOnly();
    }

    // ---------------- Common Validation Steps ----------------

    @Then("error message {string} should be displayed")
    public void error_message_should_be_displayed(String message) {
        Assert.assertTrue(driver.getPageSource().contains(message),
                "Expected error message not displayed: " + message);
    }

    @Then("validation message should be displayed")
    public void validation_message_should_be_displayed() {
        Assert.assertTrue(driver.getPageSource().contains("required"),
                "Validation message not displayed");
    }
}