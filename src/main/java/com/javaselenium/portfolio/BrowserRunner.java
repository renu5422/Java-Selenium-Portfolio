package com.javaselenium.portfolio;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserRunner {

    public static void main(String[] args) {

        System.out.println("BrowserRunner started");

        // Use Selenium Manager (bundled with Selenium 4.11+) to resolve ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Print page title
        System.out.println("Page title is: " + driver.getTitle());

        // Close browser
        driver.quit();

        System.out.println("BrowserRunner finished");
    }
}
