package TestComponents;

import org.example.CartPage;
import org.example.CheckoutPage;
import org.example.ConfirmationPage;
import org.example.ProductCatalogue;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.BaseTest;
import tests.Retry;

import java.io.IOException;
import java.util.List;

public class ErrorValidations extends BaseTest
{

    @Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
    public void LoginErrorValidation() throws IOException ,InterruptedException
    {

        String productName="ZARA COAT 3";
        //LandingPage landingPage=launchApplication();
        ProductCatalogue productCatalogue = landingPage.loginApplication("Thilakuu@gmail.com", "Rgukt@161183");
        Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage());
    }
    @Test
    public void productErrorValidation() throws IOException ,InterruptedException
    {

        String productName="ZARA COAT 3";
        ProductCatalogue productCatalogue=landingPage.loginApplication("prasad183@gmail.com","Rgukt@161183");
        List<WebElement> products=productCatalogue.getProductList();
        productCatalogue.addProductToCart(productName);
        Thread.sleep(1000);


        CartPage cartPage=productCatalogue.goToCartPage();
        Boolean match=cartPage.verifyProductDisplay("ZARA COAT 33");
        Assert.assertFalse(match);

    }



}


