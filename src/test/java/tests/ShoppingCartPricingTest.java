package tests;
import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingCartPricingTest extends BaseTest {
    @Test(description = "Cart subtotals and grand total are correct for a mixed basket")
    public void cartTotalsAreCorrect() {
        //Going to Shop Page

        WebElement shopBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Shop']")));
        shopBtn.click();

        //Buying stuff
        for(int i = 0; i <2;i++){
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h4[text()='Stuffed Frog']//following-sibling::p//a"))).click();
        }

        for(int i = 0; i <5;i++){
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h4[text()='Fluffy Bunny']//following-sibling::p//a"))).click();
        }

        for(int i = 0; i <3;i++){
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h4[text()='Valentine Bear']//following-sibling::p//a"))).click();
        }

        //Go to cart
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@id='nav-cart']"))).click();

        //verifyting subtotal of product
        String stuffedDogPrice =  wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//td[@class='ng-binding' and text()=' Stuffed Frog']//following-sibling::td"))).get(0).getText();
        String clearPrice = stuffedDogPrice.replaceAll("\\$","");
        float expectedstuffedDogSub = Float.parseFloat(clearPrice) * 2;
        String ActualstuffedDogSub =  wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//td[@class='ng-binding' and text()=' Stuffed Frog']//following-sibling::td"))).get(2).getText();
        String ActualclearPrice = ActualstuffedDogSub.replaceAll("\\$","");
        Assert.assertEquals(expectedstuffedDogSub,Float.parseFloat(ActualclearPrice));

        String fluffyBunnyPrice =  wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//td[@class='ng-binding' and text()=' Fluffy Bunny']//following-sibling::td"))).get(0).getText();
        String fluffyBunnyclearPrice = fluffyBunnyPrice.replaceAll("\\$","");
        Double expectedfluffyBunny = Double.parseDouble(fluffyBunnyclearPrice) * 5;
        String ActualfluffyBunnySub =  wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//td[@class='ng-binding' and text()=' Fluffy Bunny']//following-sibling::td"))).get(2).getText();
        String ActualfluffyBunnyclearPrice = ActualfluffyBunnySub.replaceAll("\\$","");
        Assert.assertEquals(expectedfluffyBunny,Double.parseDouble(ActualfluffyBunnyclearPrice));

        String vbPrice =  wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//td[@class='ng-binding' and text()=' Valentine Bear']//following-sibling::td"))).get(0).getText();
        String vbclearPrice = vbPrice.replaceAll("\\$","");
        float expectedvbSub = Float.parseFloat(vbclearPrice) * 3;
        String ActualvbSub =  wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//td[@class='ng-binding' and text()=' Valentine Bear']//following-sibling::td"))).get(2).getText();
        String ActualvbclearPrice = ActualvbSub.replaceAll("\\$","");
        Assert.assertEquals(expectedvbSub,Float.parseFloat(ActualvbclearPrice));
    }
}
