package com.bits.selenium.tests;

import com.bits.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormSubmissionTest extends BaseTest {

    @Test(description = "Fill and submit simple form on W3Schools and verify result contains entered data")
    public void testFormSubmission() {
        driver.get("https://www.w3schools.com/html/html_forms.asp");
        // On that page, the form in example doesn't actually submit to a server; but we'll fill inputs and click Try it Yourself to demonstrate.
        WebElement fname = driver.findElement(By.id("fname"));
        WebElement lname = driver.findElement(By.id("lname"));
        fname.clear();
        fname.sendKeys("BITS");
        lname.clear();
        lname.sendKeys("Selenium");
        // Click on the Submit button in the example (it may just reload); we'll assert that the input values are present in DOM.
        WebElement submit = driver.findElement(By.cssSelector("input[type='submit']"));
        submit.click();
        // After click, simply assert the page source contains the value
        Assert.assertTrue(driver.getPageSource().contains("BITS"), "Form submission did not reflect entered data on page source.");
    }
}
