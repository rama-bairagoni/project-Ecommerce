package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(Utilities.ListnerLogic.class)
public class TestCase2_Registration extends BaseClass
{
	
	  @Test(retryAnalyzer=Utilities.RetryLogic.class)
	  public void validCredentials() 
	  {
		 RegistrationPage register=new RegistrationPage(driver);
		 register.hoveoverAccountAndList1(driver);
		 register.signinfromhomepage();
		 register.un1();
		 register.continuebuttonm();
		 register.createaccount();
		  register.Firstnamemethod();
		  
		 // register.createaccount();
		  register.pwd();
		  register.verifyMobileno();
		 // System.out.println("Please solve the puzzle manually ,then press Enter..");
		 // register.creatnewaccountlink();
		 

}
}
