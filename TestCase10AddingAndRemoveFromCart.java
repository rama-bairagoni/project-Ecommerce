package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(ListnerLogic.class)
public class TestCase10AddingAndRemoveFromCart extends BaseClass
{
	@Test//(retryAnalyzer=RetryLogic.class)
	public void VerifingAddAndRemove()
	{
	
	ItemsAddToCartAndRemove cart=new ItemsAddToCartAndRemove(driver);
	cart.SearchProduct();
cart.verifingProductIsAddedToCart();
cart.VerifyItemsAdding1();
cart.VerifyItemsAdding2();
cart.VerifyItemsAdding3();
cart.VerifyItemsIsRemoving1();
cart.VerifyItemsIsRemoving2();
}
}