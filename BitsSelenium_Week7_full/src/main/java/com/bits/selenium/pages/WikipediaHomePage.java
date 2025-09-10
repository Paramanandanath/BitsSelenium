package com.bits.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WikipediaHomePage {
    private WebDriver driver;
    private By searchBox = By.id("searchInput");

    public WikipediaHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://www.wikipedia.org/");
    }

    public void search(String query) {
        WebElement box = driver.findElement(searchBox);
        box.clear();
        box.sendKeys(query);
        box.submit();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
