package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class ContactPage extends BasePage {

    private static final By FIELD_ERROR_SPANS = By.cssSelector("span[id$='-err']");
    private static final By FORM_LEVEL_ERROR_BANNER = By.cssSelector("div.alert-error");

    @FindBy(id = "forename")
    WebElement forenameInput;

    @FindBy(id = "email")
    WebElement emailInput;

    @FindBy(id = "telephone")
    WebElement telephoneInput;

    @FindBy(id = "message")
    WebElement messageInput;

    // NOTE: submit button markup wasn't confirmed against the live DOM -
    // this locator targets any submit-typed control inside the contact form.
    // Tighten to a specific id/class once confirmed.
    @FindBy(xpath = "//a[text()='Submit']")
    WebElement submitButton;

    // NOTE: assumed to mirror the confirmed .alert-error banner's naming
    // convention (i.e. div.alert-success). Confirm after a real successful
    // submission.
    @FindBy(css = "div.alert-success")
    WebElement successBanner;

    public ContactPage(WebDriver driver) {
        super(driver);
    }



    public ContactPage clickSubmit() {
        click(submitButton);
        return this;
    }

    public ContactPage fillMandatoryFields(String forename, String email, String telephone, String message) {
        type(forenameInput, forename);
        type(emailInput, email);
        type(telephoneInput, telephone);
        type(messageInput, message);
        return this;
    }

    /** True if the page-level "We welcome your feedback..." banner is visible. */
    public boolean isFormLevelErrorDisplayed() {
        return isDisplayedIfPresent(FORM_LEVEL_ERROR_BANNER);
    }

    /**
     * Returns whichever per-field validation error spans (id="{field}-err")
     * are currently visible. Empty once every mandatory field is valid.
     */
    public List<WebElement> getVisibleFieldErrors() {
        return findAll(FIELD_ERROR_SPANS).stream()
                .filter(WebElement::isDisplayed)
                .collect(Collectors.toList());
    }

    public boolean isSuccessBannerDisplayed() {
        return isDisplayedIfPresent(By.cssSelector("div.alert-success"));
    }

    public String getSuccessBannerText() {
        return textOf(successBanner);
    }

    private boolean isDisplayedIfPresent(By locator) {
        try {
            return waitVisible(find(locator)).isDisplayed();
        } catch (Exception notShown) {
            return false;
        }
    }
}
