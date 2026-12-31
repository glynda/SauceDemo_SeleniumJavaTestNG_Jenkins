package com.saucedemo.tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.Constants;

import java.lang.reflect.Method;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest(){
        LoginPage loginPage = new LoginPage(driver,log);
        loginPage.login(Constants.USERNAME,Constants.PASSWORD);
        Assert.assertTrue(loginPage.getCurrentUrl().contains("inventory"),"Login failed.");
    }
}
