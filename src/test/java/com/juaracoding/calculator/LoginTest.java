package com.juaracoding.calculator;

import java.net.MalformedURLException;

import org.testng.Assert;

import org.testng.annotations.Test;

import com.juaracoding.calculator.screens.InventoryScreen;
import com.juaracoding.calculator.screens.LoginScreen;
import com.juaracoding.calculator.utils.DriverUtil;

public class LoginTest {

    @Test()
    public void TC0001() throws MalformedURLException {
        DriverUtil driverUtil = new DriverUtil();
        LoginScreen loginScreen = new LoginScreen(driverUtil.getDriver());
        InventoryScreen inventoryScreen = new InventoryScreen(driverUtil.getDriver());

        loginScreen.login("standard_user", "secret_sauce");

        String actual = inventoryScreen.getTitle();
        String expected = "PRODUCTS";

        Assert.assertEquals(actual, expected);

        driverUtil.quitApp();
    }

}
