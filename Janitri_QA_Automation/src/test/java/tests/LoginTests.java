package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        LoginPage lp = new LoginPage(driver);
        Assert.assertFalse(lp.isLoginButtonEnabled(), "Login button should be disabled when fields are empty");
    }

    @Test
    public void testPasswordMaskedbutton() {
        LoginPage lp = new LoginPage(driver);
        lp.enterPassword("test123");
        Assert.assertEquals(lp.getPasswordFieldType(), "password", "Password should be masked");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        LoginPage lp = new LoginPage(driver);
        lp.enterUserId("invalid@test.com");
        lp.enterPassword("wrongpass");
        lp.clickLogin();
        Assert.assertTrue(lp.isErrorMessageDisplayed(), "Error message should be displayed for invalid login");
    }
}
