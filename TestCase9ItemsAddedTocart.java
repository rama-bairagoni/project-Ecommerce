package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


//@Listeners(ListnerLogic.class)
public class TestCase9ItemsAddedTocart extends BaseClass
{
	@Test//(retryAnalyzer=RetryLogic.class)
	public void productsAddingToCart()
	{
		AddToCartPage addingcarttopage=new AddToCartPage(driver);
		addingcarttopage.searchTextfieldToEneterText();
		addingcarttopage.verifingItemIsAddedToCart();
		addingcarttopage.Adding2ProductToCart();
		addingcarttopage.Adding3ProductToCart();
		//addingcarttopage.VerifyingGotoOptionsIsThere(driver);
	
}
}
