package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashBoardPage {
    
    private WebDriver driver;

    // Constructor
    public DashBoardPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By popupCloseButton = By.xpath("//button[@aria-label='Close']"); 
    private By profileDropdown = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private By supportLink = By.linkText("Support");
    private By gettingStartedText = By.xpath("//h6[normalize-space()='Getting Started with OrangeHRM']");

    // Actions
    public void closePopupIfPresent() {
        if (!driver.findElements(popupCloseButton).isEmpty()) {
            driver.findElement(popupCloseButton).click();
        }
    }

    public void clickProfileDropdown() {
        driver.findElement(profileDropdown).click();
    }

    public void clickSupport() {
        driver.findElement(supportLink).click();
    }

    public boolean isGettingStartedTextVisible() {
        return !driver.findElements(gettingStartedText).isEmpty() &&
               driver.findElement(gettingStartedText).isDisplayed();
    }
}
