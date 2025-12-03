package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(ListnerLogic.class)
public class TestCase14Give5StarRating extends BaseClass
{
	@Test(retryAnalyzer=Utilities.RetryLogic.class)
	public void VerifingRatingPage() 
	{
		GivingFiveStarRatingPage Rating=new GivingFiveStarRatingPage(driver);
		Rating.hoveoverAccountAndList(driver);
		Rating.signinfromhomepage();
		Rating.un();
		Rating.cnt();
		Rating.pwd();
		
		Rating.signinb();
		Rating.hoveoverAccountAndList1(driver);
		Rating.shoppingCart();
		Rating.verifingLastOrderedProduct();
		Rating.lastOrderedProduct();
		Rating.eligibilityOptionForGive5StarRating();
	}

}
