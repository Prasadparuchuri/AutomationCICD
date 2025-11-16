//package org.example;
//
//import Test.AbstractComponent.AbstractComponent;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class CheckoutPage extends AbstractComponent {
//
//    WebDriver driver;
//
//    public CheckoutPage(WebDriver driver) {
//        super(driver);
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }
//
//    @FindBy(css = ".action__submit")
//    WebElement submit;
//
//    @FindBy(css = "input[placeholder='Select Country']")
//    WebElement country;
//
//    By results = By.cssSelector(".ta-results");
//
//
//    public ConfirmationPage submitOrder() {
//        // ✅ Replace old submitOrder() with this
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(submit));
//        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
//        submit.click();
//        return new ConfirmationPage(driver);
//    }
//    public void selectCountry(String countryName) {
//        // Type the country name
//        country.sendKeys(countryName);
//
//        // Wait for the dropdown option to appear in DOM
//        By dynamicCountry = By.xpath("//button[contains(@class,'ta-item') and contains(text(),'" + countryName + "')]");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(dynamicCountry));
//
//        // Click using JavaScript to avoid overlay/animation issues
//        WebElement countryButton = driver.findElement(dynamicCountry);
//        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", countryButton);
//
//        // Optional: small pause to let submit button become active
//        try { Thread.sleep(500); } catch (InterruptedException e) {}
//    }
//
//
//}


package org.example;

import Test.AbstractComponent.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutPage extends AbstractComponent {

    WebDriver driver;

    @FindBy(css = ".action__submit")
    WebElement submit;

    @FindBy(css = "input[placeholder='Select Country']")
    WebElement country;

    By results = By.cssSelector(".ta-results");

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Fully reliable selectCountry method
    public void selectCountry(String countryName) throws InterruptedException {
        // Type the country name
        country.sendKeys(countryName);

        // Wait for dropdown to populate
        Thread.sleep(1500); // wait for options to appear

        // Find all dropdown options
        List<WebElement> options = driver.findElements(By.cssSelector(".ta-results button.ta-item"));

        // Loop and click the matching country
        for (WebElement option : options) {
            if (option.getText().trim().equalsIgnoreCase(countryName)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
                break;
            }
        }

        // Optional small pause to let submit button become active
        Thread.sleep(500);
    }

    // Submit order reliably
    public ConfirmationPage submitOrder() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(submit));

        // Scroll into view just in case
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);

        // Click submit
        submit.click();

        return new ConfirmationPage(driver);
    }
}
