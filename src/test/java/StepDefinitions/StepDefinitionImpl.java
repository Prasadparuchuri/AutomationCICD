package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.*;
import org.testng.Assert;
import tests.BaseTest;
import java.io.IOException;

public class StepDefinitionImpl extends BaseTest {

    public LandingPage landingPage;
    public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;

    @Given("I landed on Ecommerce Page")
    public void I_landed_on_Ecommerce_Page() throws IOException {
        landingPage = launchApplication();
    }

    @Given("^logged in with username (.+) and password (.+)$")
    public void logged_in_username_and_password(String username, String password) {
        username = username.replaceAll("^\"|\"$", "");
        password = password.replaceAll("^\"|\"$", "");
        System.out.println("🔑 Logging in with username: " + username);
        productCatalogue = landingPage.loginApplication(username, password);
    }

    // ✅ FIXED: wait removed, rely on ProductCatalogue waits
    @When("^I add product (.+) to cart$")
    public void I_add_product_to_cart(String productName) {
        productCatalogue.addProductToCart(productName);
    }

    // ✅ FIXED: added clear assert message
    @When("^checkout (.+) and submit the order$")
    public void checkout_submit_order(String productName) throws InterruptedException {
        CartPage cartPage = productCatalogue.goToCartPage();
        boolean match = cartPage.verifyProductDisplay(productName);
        Assert.assertTrue(match, "❌ Product not found in Cart: " + productName);

        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry("India");
        confirmationPage = checkoutPage.submitOrder();
    }

    @Then("{string} message is displayed on confirmation page")
    public void message_is_displayed_on_confirmationPage(String expectedMessage) {
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase(expectedMessage),
                "Expected: " + expectedMessage + " | Found: " + confirmMessage);
    }

    @Then("^\"([^\"]*)\" message is displayed$")
    public void something_message_is_displayed_(String strArg1) {
        Assert.assertEquals(strArg1, landingPage.getErrorMessage());
        driver.close();
    }
}
