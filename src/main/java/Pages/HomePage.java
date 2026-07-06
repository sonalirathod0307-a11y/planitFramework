package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[text()='Contact']")
    WebElement contactNavLink;

    @FindBy(xpath = "//a[text()='Shop']")
    WebElement shopNavLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }


    public ContactPage goToContactPage(WebDriver driver) {
        click(contactNavLink);
        return new ContactPage(driver);
    }


}