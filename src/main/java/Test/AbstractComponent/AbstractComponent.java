
package Test.AbstractComponent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import org.example.CartPage;
import org.example.OrderPage;
// ... rest of imports


import java.time.Duration;

public class AbstractComponent {

    WebDriver driver;

    // ✅ Constructor
    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ Common locators
    @FindBy(css = "[routerlink*='/dashboard/cart']")
    protected WebElement cartHeader;

    @FindBy(css = "[routerlink*='myorders']")
    protected WebElement orderHeader;

    // ✅ Wait until element located by By is visible
    public void waitForElementToAppear(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ✅ Wait until WebElement is visible
    public void waitForWebElementToAppear(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

//    // ✅ Wait until element disappears (simple sleep for now)
//    public void waitForElementToDisappear(WebElement element) throws InterruptedException {
//        Thread.sleep(1000);
//        // Better alternative:
//        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        // wait.until(ExpectedConditions.invisibilityOf(element));
//    }
   public void waitForElementToDisappear(WebElement element)
   {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.invisibilityOf(element));
    }


    // ✅ Navigation helpers
    public CartPage goToCartPage() {
        cartHeader.click();
        return new CartPage(driver);
    }

    public OrderPage goToOrdersPage() {
        orderHeader.click();
        return new OrderPage(driver);
    }
}
