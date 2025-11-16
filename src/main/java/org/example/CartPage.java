package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;  // ⚡ added
import org.openqa.selenium.support.ui.WebDriverWait;  // ⚡ added
import java.time.Duration;  // ⚡ added
import java.util.List;

public class CartPage extends Test.AbstractComponent.AbstractComponent {

    WebDriver driver;

    @FindBy(css = ".totalRow button")
    WebElement checkoutEle;

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProducts;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ FIXED: add wait + trim/case-insensitive
    public boolean verifyProductDisplay(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(cartProducts));

        boolean match = cartProducts.stream()
                .anyMatch(product -> product.getText().trim().equalsIgnoreCase(productName.trim()));
        System.out.println("🧾 Cart contains product match: " + match);
        return match;
    }

    public CheckoutPage goToCheckout() {
        checkoutEle.click();
        return new CheckoutPage(driver);
    }

    public OrderPage goToOrdersPage() {
        orderHeader.click();
        return new OrderPage(driver);
    }
}
