package module1package.Amazon2Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(ListnerLogic.class)
public class TestCase6SeacrhFilters extends BaseClass
{
	
	    @Test//(//retryAnalyzer=RetryLogic.class)
	    public void testSearchWithFilters1() 
	    {
	    	SearchFilterPage filter=new SearchFilterPage(driver);
	    	filter.SearchProduct();
	    	filter.CheckCategory();
	    	filter.CheckCategory2();
	    	filter.CheckCategory3();
	    	filter.CheckCategory4();
	    	
	    	
	    }
	    
}



