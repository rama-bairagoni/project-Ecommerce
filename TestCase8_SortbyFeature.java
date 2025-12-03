package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class TestCase8_SortbyFeature extends BaseClass
{
	@Test(retryAnalyzer=Utilities.RetryLogic.class)
	public void VerifySort() {
		
	
	SortingPage sort=new SortingPage(driver);
	sort.VerifySearchProduct();

	sort.VerifingSort();
	sort.sorting();
	sort.allPricesOfShoes();
	sort.allRatingsOfShoes();
	
}
}
