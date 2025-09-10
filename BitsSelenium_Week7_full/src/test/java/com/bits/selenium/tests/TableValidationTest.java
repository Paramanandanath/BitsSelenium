package com.bits.selenium.tests;

import com.bits.selenium.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TableValidationTest extends BaseTest {

    @Test(description = "Validate table contents on W3Schools table example")
    public void testTableContents() {
        driver.get("https://www.w3schools.com/html/html_tables.asp");
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr"));
        boolean found = false;
        for (WebElement row : rows) {
            if (row.getText().contains("Island Trading")) {
                found = true;
                break;
            }
        }
        Assert.assertTrue(found, "Expected company 'Island Trading' not found in table.");
    }
}
