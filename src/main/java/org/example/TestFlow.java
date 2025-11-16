package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestFlow {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        LandingPage landingPage = new LandingPage(driver);
        landingPage.goTo();

        ProductCatalogue productCatalogue = landingPage.loginApplication("prasad183@gmail.com", "Rgukt@161183");

        String productName = "ADIDAS ORIGINAL";
        productCatalogue.addProductToCart(productName);
        System.out.println("✅ Product added to cart: " + productName);

        CartPage cartPage = productCatalogue.goToCartPage();
        if (cartPage.verifyProductDisplay(productName))
        {
            System.out.println("✅ Product verified in cart: " + productName);
        }

        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry("india");
        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        String confirmMessage = confirmationPage.getConfirmationMessage();
        System.out.println("✅ Order placed successfully. Confirmation message: " + confirmMessage);

        driver.quit();
    }
}
