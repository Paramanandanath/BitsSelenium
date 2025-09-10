package com.bits.selenium.tests;

import com.bits.selenium.base.BaseTest;
import com.bits.selenium.pages.GoogleHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleSearchTest extends BaseTest {

    @Test(description = "Search on Google and verify title contains search term")
    public void testGoogleSearchTitle() {
        GoogleHomePage google = new GoogleHomePage(driver);
        google.open();
        google.search("BITS Pilani");
        Assert.assertTrue(google.getTitle().toLowerCase().contains("bits pilani"), "Title did not contain expected text");
    }
}
