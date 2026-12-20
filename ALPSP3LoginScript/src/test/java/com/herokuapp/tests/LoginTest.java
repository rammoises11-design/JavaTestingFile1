package com.herokuapp.tests;

import com.herokuapp.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;


    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
    }


    @Test
    public void testSuccessfulLogin() {

        // Open login page
        driver.get(
                "https://the-internet.herokuapp.com/login"
        );
        // Enter valid credentials
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");

        // Click Login
        loginPage.clickLogin();

        // Verify successful login
        Assert.assertEquals(
                loginPage.getSecureAreaHeading(),
                "Secure Area",
                "The Secure Area heading was not displayed."
        );
    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}