package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(Utilities.ListnerLogic.class)
public class TestCase5SearchingProduct extends BaseClass
{
	@Test(retryAnalyzer=Utilities.RetryLogic.class)
	public void searchingaProduct() 
	{
		HomePage searchtextfield=new HomePage(driver);
	
		searchtextfield.SearchProduct();
		
	  
		
	}

}
