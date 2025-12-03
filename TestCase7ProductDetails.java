package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


//@Listeners(ListnerLogic.class)
public class TestCase7ProductDetails extends BaseClass
{
	@Test//(retryAnalyzer=RetryLogic.class)
	public void productDetailsAll() 
	{
		ProductDetailsPage Productdetails=new ProductDetailsPage(driver);
		Productdetails.SearchProduct(driver);
		Productdetails.selectedProductDisplay();
		//Productdetails.productPrice();
		Productdetails.customerReviewDropdown();
		Productdetails.reviewOptionDisplayed();
		
		
	}

}
