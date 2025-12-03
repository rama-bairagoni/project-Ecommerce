package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;



public class TestCase3_EditProfile extends BaseClass
{
	@Test()
	public void EditProifleInformation()
	{
		
	EditProfilePage editprofile=new EditProfilePage(driver);
	editprofile.hoveoverAccountAndList1(driver);
	editprofile.signinfromhomepage();
	editprofile.un();
	  
	  editprofile.cnt();
	  editprofile.pwd();
	  editprofile.signinb();

	  editprofile.hoveoverAccountAndList(driver);
	  editprofile.youraccountmethod();
	  editprofile.loginAndSecuritymethod();
	  editprofile.nameEditmethod();
	  editprofile.updateName();
	  editprofile.savChangesMathod();
	  
}
}
