package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By userId = By.id("username");
    By password = By.id("password");
    By loginBtn = By.id("login-btn");
    By eyeIcon = By.id("eye-icon");
    By errorMsg = By.id("error-msg");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUserId(String uid) {
        driver.findElement(userId).sendKeys(uid);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void togglePasswordVisibility() {
        driver.findElement(eyeIcon).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginBtn).isEnabled();
    }

    public String getPasswordFieldType() {
        return driver.findElement(password).getAttribute("type");
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElement(errorMsg).isDisplayed();
    }
}
