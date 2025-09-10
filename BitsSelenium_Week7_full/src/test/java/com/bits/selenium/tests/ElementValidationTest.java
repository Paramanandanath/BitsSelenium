package com.bits.selenium.tests;

import com.bits.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ElementValidationTest extends BaseTest {

    @Test(description = "Validate Wikipedia central logo presence")
    public void testLogoPresence() {
        driver.get("https://www.wikipedia.org/");
        WebElement logo = driver.findElement(By.className("central-featured-logo"));
        Assert.assertTrue(logo.isDisplayed(), "Wikipedia logo should be visible");
    }
}
