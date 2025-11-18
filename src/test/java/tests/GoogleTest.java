package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyTitle() {
        driver.get("https://google.com");
        Assert.assertTrue(driver.getTitle().contains("Google"));
    }
}
