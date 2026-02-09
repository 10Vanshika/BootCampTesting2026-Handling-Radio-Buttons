package com.Coforge.RadioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import java.util.List;

public class RadioButtonsDemo2 {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.easemytrip.com/");
    }

    @Test
    public void countAndPrintRadioButtons() {
        List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio']"));
        System.out.println("Total Radio Buttons: " + radios.size());
        for (WebElement r : radios) {
            System.out.println("Radio Text: " + r.getAccessibleName());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}