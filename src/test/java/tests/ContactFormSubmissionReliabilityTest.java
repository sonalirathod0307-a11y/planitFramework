package tests;

import Pages.ContactPage;
import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactFormSubmissionReliabilityTest extends BaseTest {

    @Test(invocationCount = 5,
            description = "Submitting a fully populated contact form succeeds every time (5/5 runs)")
    public void validSubmissionSucceeds() {
        ContactPage contactPage = onHomePage().goToContactPage(getDriver(By.xpath("//td[@class='ng-binding' and text()=' Stuffed Frog']//following-sibling::td")));

        contactPage.fillMandatoryFields(
                "Grace",
                "grace.hopper@example.com",
                "0210005678",
                "Automated by the Planit technical assessment suite - reliability run.");

        contactPage.clickSubmit();

        Assert.assertTrue(
                contactPage.isSuccessBannerDisplayed(),
                "Success confirmation banner did not appear after a valid submission");

        String bannerText = contactPage.getSuccessBannerText();
        Assert.assertTrue(
                bannerText.toLowerCase().contains("thank"),
                "Expected the success message to read as a thank-you confirmation, but got: '" + bannerText + "'");
    }
}
