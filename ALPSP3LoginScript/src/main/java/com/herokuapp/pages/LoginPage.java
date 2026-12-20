package com.herokuapp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button.radius");
    private By secureAreaHeading = By.cssSelector("div.example h2");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username){
        driver.findElement(usernameField).sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    // Click Login button
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // Read login result
    public String getSecureAreaHeading() {
        return driver.findElement(secureAreaHeading).getText();
    }
}
