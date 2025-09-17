package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.LoginPage;

import java.time.Duration;

public class LoginTest extends BaseClass {

    private LoginPage loginpage;

    @Given("I am on the OrangeHRM login page")
    public void i_am_on_the_orange_hrm_login_page() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginpage = new LoginPage(driver);
    }

    @Given("I have entered a valid username and password")
    public void i_have_entered_a_valid_username_and_password() {
        loginpage.enterUsername("Admin");
        loginpage.enterPassword("admin123");
    }

    @When("I click on the login button")
    public void i_click_on_the_login_button() {
        loginpage.clickLogin();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dashboardHeader = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']"))
        );
        Assert.assertTrue(dashboardHeader.isDisplayed(), "Dashboard should be visible after login");
    }

    @Given("I have entered invalid {string} and {string}")
    public void i_have_entered_invalid_and(String user, String pass) {
        loginpage.enterUsername(user);
        loginpage.enterPassword(pass);
    }

    @Then("I should see an error message indicating {string}")
    public void i_should_see_an_error_message_indicating(String expectedError) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
            )
        );
        String actualError = errorMsg.getText();
        Assert.assertEquals(actualError, expectedError, "Error message did not match!");
    }
}
