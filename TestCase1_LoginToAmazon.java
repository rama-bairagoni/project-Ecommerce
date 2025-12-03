package module1package.Amazon2Project;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utilities.ExcelSheetPage;
//@Listeners(ListnerLogic.class)
public class TestCase1_LoginToAmazon extends BaseClass
{
  
	@DataProvider(name ="ValidLoginData")
	  public Object[][] getValidLoginData() throws EncryptedDocumentException, IOException
	  {
		  
		  return ExcelSheetPage.getValidLoginData("C:\\\\Users\\\\Bommena Maha Sri\\\\Amazon2Project\\\\excelsheet\\\\userdetails.xlsx","Sheet1");
	  }

	  @Test(dataProvider= "ValidLoginData")
	  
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


	 /*
	  
	  LoginPage loginpage=new LoginPage(driver);
	 loginpage.un("7680903863");
	  loginpage.cnt();
	  loginpage.pwd("ramahi@143");
	  loginpage.signinb();
	  ExcelSheetPage excel=new ExcelSheetPage();
	  String un=excel.getUsername(driver);
	  String pwd=excel.getPassword(driver);
	  
	  loginpage.un(un);
	  loginpage.cnt(driver);
	  loginpage.pwd(pwd);
	  loginpage.signinb(driver);
	
	*/
	  
	 
  
