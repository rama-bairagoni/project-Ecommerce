package module1package.Amazon2Project;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(ListnerLogic.class)
public class TestCase15 extends BaseClass
{
@Test//(retryAnalyzer=RetryLogic.class)
public void TillAddTocardVerifing() 
{
	TillAddToCartPage cart=new TillAddToCartPage(driver);
	cart.SearchProduct();
	cart.verifingProductIsAddedToCart();
	
	cart.GoToCartOptiontoclick();
}
}
	

