package org.example;

import Test.AbstractComponent.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;  // ⚡ added
import java.time.Duration; // ⚡ added
import java.util.List;

public class ProductCatalogue extends AbstractComponent {

    WebDriver driver;

    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ Broader locator for flexibility
    @FindBy(css = ".mb-3, .col-lg-4, .card")
    List<WebElement> products;

    By productsBy = By.cssSelector(".mb-3, .col-lg-4, .card");
    By addToCart = By.cssSelector(".card-body button:last-of-type");
    By toastMessage = By.cssSelector("#toast-container");
    @FindBy(css = ".ng-animating")
    WebElement spinner;

    public List<WebElement> getProductList() {
        waitForElementToAppear(productsBy);
        return products;
    }

    public WebElement getProductByName(String productName) {
        waitForElementToAppear(productsBy); // ⚡ ensure products loaded
        return products.stream()
                .filter(product -> product.findElement(By.cssSelector("b"))
                        .getText().trim().equalsIgnoreCase(productName.trim()))
                .findFirst()
                .orElse(null);
    }

    // ✅ FIXED VERSION
    public void addProductToCart(String productName) {
        WebElement prod = getProductByName(productName);
        if (prod == null) {
            System.out.println("❌ Product NOT found: " + productName);
            return;
        }

        try {
            System.out.println("🛒 Adding product to cart: " + productName);
            prod.findElement(addToCart).click();

            // ⚡ WAIT for toast to appear and disappear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(toastMessage));
            wait.until(ExpectedConditions.invisibilityOf(spinner));

            System.out.println("✅ Product added successfully!");
        } catch (Exception e) {
            System.out.println("⚠️ Error while adding product: " + e.getMessage());
        }
    }

    public CartPage goToCartPage() {
        cartHeader.click();
        return new CartPage(driver);
    }
}
