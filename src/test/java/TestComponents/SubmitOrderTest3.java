package TestComponents;

import Test.data.DataReader;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.DataProvider;
import tests.BaseTest;
import org.example.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest3 extends BaseTest
{
    //String productName="ZARA COAT 3";
    String product;
    @Test(dataProvider = "getData",groups={"Purchase"})
    public void submitorder(HashMap<String,String>input) throws IOException ,InterruptedException
    {

        this.product = product;
        //LandingPage landingPage=launchApplication();
        ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"),input.get("password"));
        List<WebElement> products=productCatalogue.getProductList();
        productCatalogue.addProductToCart(input.get("product"));
        Thread.sleep(1000);
        CartPage cartPage=productCatalogue.goToCartPage();

        Boolean match=cartPage.verifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);
        CheckoutPage checkoutPage=cartPage.goToCheckout();
        checkoutPage.selectCountry("India");
        Thread.sleep(1000);
        ConfirmationPage confirmationPage=checkoutPage.submitOrder();
        String confirmMessage=confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER"));

    }

    @Test(dependsOnMethods = {"submitorder"})
    public void orderHistoryTest()
    {
        ProductCatalogue productCatalogue=landingPage.loginApplication("prasad183@gmail.com","Rgukt@161183");
        OrderPage orderPage=productCatalogue.goToOrdersPage();

        Assert.assertTrue(orderPage.verifyOrderDisplay(product));
    }

    @DataProvider
    public Object[][] getData() throws IOException
    {
        List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\Test\\data\\PurchaseOrder.json");
        return new Object[][]{{data.get(0)},{data.get(1)}};
    }


}

 //map.put("email","praveen143@gmail.com");
//        map.put("password","Rgukt@161183");
//        map.put("product","ADIDAS ORIGINAL");
//
//        HashMap<String,String> map1=new HashMap<String,String>();
//        map1.put("email","prasad183@gmail.com");
//        map1.put("password","Rgukt@161183");
//        map1.put("product","ZARA COAT 3");
