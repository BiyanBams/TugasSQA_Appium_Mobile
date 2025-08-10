package com.juaracoding.calculator.screens;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import com.juaracoding.calculator.components.HeaderComponent;
import com.juaracoding.calculator.utils.DragPositionUtil;
import com.juaracoding.calculator.utils.PinchUtil;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;



public class InventoryScreen {
  private AndroidDriver driver;
  private By header = AppiumBy.xpath("//android.widget.TextView[@text=\"PRODUCTS\"]");
  private By productCards = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Item\"]");
  private By scrollView = AppiumBy.xpath("//android.widget.ScrollView[@content-desc=\"test-PRODUCTS\"]");
  private By buttonDrag = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"test-Drag Handle\"])[1]");
  private By productTitleBackpack = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"test-Item\"])[1]/android.view.ViewGroup/android.widget.ImageView");
  private By gesturePinch = AppiumBy .xpath("//android.view.ViewGroup[@content-desc=\"test-Image Container\"]/android.widget.ImageView");

  private HeaderComponent headerComponent;

  public InventoryScreen(AndroidDriver driver, HeaderComponent headerComponent) {
    this.driver = driver;
    this.headerComponent = headerComponent;
  }

  public InventoryScreen(AndroidDriver driver) {
    this.driver = driver;
  }

  public String getTitle() {
    return driver.findElement(header).getText();
  }

  public int getTotalProduct() {
    return driver.findElements(productCards).size();
  }

  public String getTotalCart() {
    return driver.findElement(headerComponent.getTotalByOne()).getText();
  }

  public void openFirstProduct() {
    driver.findElements(productTitleBackpack).get(0).click();
  }

  

  public void scrollDown(double percent) {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    Map<String, Object> params = new HashMap<String, Object>();
    params.put("elementId", driver.findElement(scrollView));
    params.put("direction", "down");
    params.put("percent", percent);
    params.put("speed", 1000);

    js.executeScript("mobile: scrollGesture", params);
  }

  public void drag(DragPositionUtil dragPositionUtil) {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    Map<String, Object> params = new HashMap<String, Object>();

    int x = driver.findElement(scrollView).getLocation().getX() + dragPositionUtil.getCustomX();
    int y = driver.findElement(scrollView).getLocation().getY() - dragPositionUtil.getCustomY();

    params.put("elementId", driver.findElement(buttonDrag));
    params.put("endX", x);
    params.put("endY", y);
    params.put("speed", 5000);

    js.executeScript("mobile: dragGesture", params);

  }
  public void zoomIn(PinchUtil pinchUtil) {
        performPinchGesture(
            pinchUtil.getFinger1StartPos(),
            pinchUtil.getFinger1EndPos(),
            pinchUtil.getFinger2StartPos(),
            pinchUtil.getFinger2EndPos(),
            pinchUtil.getDuration()
        );
    }

    public void zoomOut(PinchUtil pinchUtil) {
        // Swap start and end for pinch out (zoom out)
        performPinchGesture(
            pinchUtil.getFinger1EndPos(),
            pinchUtil.getFinger1StartPos(),
            pinchUtil.getFinger2EndPos(),
            pinchUtil.getFinger2StartPos(),
            pinchUtil.getDuration()
        );
    }

    private void performPinchGesture(int[] f1Start, int[] f1End, int[] f2Start, int[] f2End, long duration) {
        WebElement element = driver.findElement(gesturePinch);

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");

        Sequence seq1 = new Sequence(finger1, 0);
        Sequence seq2 = new Sequence(finger2, 0);

        seq1.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), f1Start[0], f1Start[1]));
        seq1.addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        seq1.addAction(finger1.createPointerMove(Duration.ofMillis(duration), PointerInput.Origin.viewport(), f1End[0], f1End[1]));
        seq1.addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        seq2.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), f2Start[0], f2Start[1]));
        seq2.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        seq2.addAction(finger2.createPointerMove(Duration.ofMillis(duration), PointerInput.Origin.viewport(), f2End[0], f2End[1]));
        seq2.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(seq1, seq2));
    }
  
}
  