package tests;

import Pages.ContactPage;
import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactFormValidationTest extends BaseTest {

    @Test(description = "Submitting an empty contact form surfaces field-level "
            + "validation errors, and filling in the required fields clears them")
    public void emptySubmitShowsErrors_thenClearsOnValidInput() {
        ContactPage contactPage = onHomePage().goToContactPage(getDriver(By.xpath("//td[@class='ng-binding' and text()=' Stuffed Frog']//following-sibling::td")));

        contactPage.clickSubmit();

        Assert.assertTrue(
                contactPage.isFormLevelErrorDisplayed(),
                "Expected the 'We welcome your feedback...' banner after submitting an empty form");
        Assert.assertFalse(
                contactPage.getVisibleFieldErrors().isEmpty(),
                "Expected at least one per-field validation error after submitting an empty form, but none were shown");

        contactPage.fillMandatoryFields(
                "Ada",
                "ada.lovelace@example.com",
                "0210001234",
                "Automated by the Planit technical assessment suite.");

        Assert.assertFalse(
                contactPage.isFormLevelErrorDisplayed(),
                "Form-level error banner was still visible after all mandatory fields were populated correctly");
    }
}
