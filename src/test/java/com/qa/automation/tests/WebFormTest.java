package com.qa.automation.tests;

import com.qa.automation.base.BaseTest;
import com.qa.automation.pages.WebFormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Sample TestNG suite verifying form interaction using the Page Object Model.
 */
public class WebFormTest extends BaseTest {

    @Test(description = "Verify submitting the web form displays Received confirmation")
    public void shouldDisplayConfirmationMessageAfterSubmittingForm() {
        WebFormPage webFormPage = new WebFormPage(getDriver())
                .open()
                .enterText("Selenium Java OOP")
                .submit();

        Assert.assertEquals(
                webFormPage.getConfirmationMessage(),
                "Received!",
                "Confirmation message should match after submitting the form"
        );
    }
}
