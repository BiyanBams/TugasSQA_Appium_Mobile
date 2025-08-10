package com.juaracoding.calculator;

import java.net.MalformedURLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.juaracoding.calculator.components.HeaderComponent;
import com.juaracoding.calculator.screens.InventoryScreen;
import com.juaracoding.calculator.screens.LoginScreen;
import com.juaracoding.calculator.utils.DragPositionUtil;
import com.juaracoding.calculator.utils.DriverUtil;
import com.juaracoding.calculator.utils.PinchUtil;

public class InventoryTest {

  // test scroll produk
  @Test()
  public void TC0007() throws MalformedURLException {
    DriverUtil driverUtil = new DriverUtil();
    LoginScreen loginScreen = new LoginScreen(driverUtil.getDriver());
    InventoryScreen inventoryScreen = new InventoryScreen(driverUtil.getDriver());

    // Pre condition (sebelum melakukan test)
    loginScreen.login();

    // TODO: separate this code (logic hardcode)
    int actual = inventoryScreen.getTotalProduct();
    inventoryScreen.scrollDown(3);
    actual += inventoryScreen.getTotalProduct();

    int expected = 6;

    Assert.assertEquals(actual, expected);

    driverUtil.quitApp();
  }

  // Test Drag N drop
  @Test()
  public void TC0008() throws MalformedURLException {
    DriverUtil driverUtil = new DriverUtil();
    HeaderComponent headerComponent = new HeaderComponent(driverUtil.getDriver());
    LoginScreen loginScreen = new LoginScreen(driverUtil.getDriver());

    InventoryScreen inventoryScreen = new InventoryScreen(driverUtil.getDriver(), headerComponent);

    // Pre condition (sebelum melakukan test)
    loginScreen.login();

    inventoryScreen.drag(new DragPositionUtil(200, 100));

    String expected = "1";
    String actual = inventoryScreen.getTotalCart();
    Assert.assertEquals(actual, expected);

    driverUtil.quitApp();
  }


   @Test
    public void TC0010_zoomInOutProductImage() throws MalformedURLException {
        DriverUtil driverUtil = new DriverUtil();
        LoginScreen loginScreen = new LoginScreen(driverUtil.getDriver());
        InventoryScreen inventoryScreen = new InventoryScreen(driverUtil.getDriver());

        // Login dulu
        loginScreen.login();

        // Buka produk pertama
        inventoryScreen.openFirstProduct();

        // Tentukan center dan offset
        int centerX = 300;
        int centerY = 600;
        int offset = 100;
        double scale = 2.0;
        long duration = 700;

        // Buat objek pinch util
        PinchUtil pinchUtil = new PinchUtil(centerX, centerY, offset, scale, duration);

        // Zoom in (pinch in)
        inventoryScreen.zoomIn(pinchUtil);

        // Beri jeda sebentar supaya gerak terlihat
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        // Zoom out (pinch out)
        inventoryScreen.zoomOut(pinchUtil);

        driverUtil.quitApp();
    }
}