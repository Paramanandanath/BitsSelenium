package com.bits.selenium.tests;

import com.bits.selenium.base.BaseTest;
import com.bits.selenium.pages.WikipediaHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test(description = "Search on Wikipedia and verify the resulting page title")
    public void testNavigationToWikipedia() {
        WikipediaHomePage wiki = new WikipediaHomePage(driver);
        wiki.open();
        wiki.search("Automation");
        // small wait to let page load title change (implicit in real runs)
        Assert.assertTrue(wiki.getTitle().toLowerCase().contains("automation"), "Title did not contain 'Automation'");
    }
}
