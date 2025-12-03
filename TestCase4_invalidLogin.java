package module1package.Amazon2Project;



import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utilities.ExcelSheetPage;
@Listeners//(ListnerLogic.class)
public class TestCase4_invalidLogin extends BaseClass
{
	@DataProvider(name ="InValidLoginData")
	  public Object[][] getInValidLoginData() throws EncryptedDocumentException, IOException
	  {
		  
		  return ExcelSheetPage.getInValidLoginData("C:\\\\\\\\Users\\\\\\\\Bommena Maha Sri\\\\\\\\Amazon2Project\\\\\\\\excelsheet\\\\\\\\userdetails.xlsx", "Sheet1");
	  }
	  @Test(dataProvider= "InValidLoginData")
	  
		  public void validLogin(String user,String password)
		  {
		  HomePage homepage=new HomePage(driver);
		  homepage.hoveoverAccountAndList(driver);
		  homepage.signinfromhomepage();
		  
		  
		  
			 // System.out.println("from Excel : "+ user  +"Password" +password);
			  LoginPage loginpage=new LoginPage(driver);
			  loginpage.un(user);
			  loginpage.cnt();
			  loginpage.pwd(password);
			  loginpage.signinb(driver);
		  }
	  }