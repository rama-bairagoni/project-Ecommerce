package module1package.Amazon2Project;

import org.testng.annotations.Test;

public class TestCase11CheckOut extends BaseClass
{
	@Test
	public void VerifyAdressnadPaymentAndReview()
	{
		CheckOutPage check=new CheckOutPage(driver);
		check.verifingSearchtextfieldToEnter();
		check.verifingProductIsAddedToCart();
		check.verifingProductIsGoingToCart();
		check.ProductIsGoingToProccedtoPay();
		check.un();
		check.cnt();
		check.pwd();
		check.signinb();
		check.CheckingAdress();
		check.VerifyNewAdressAdding();
		check.sendingInputToNameTextfiled();
		check.sendingInputToMobilenoTextfiled();
		check.sendingInputTopincodeTextfiled();
		check.sendingInputToAreaTextfiled();
		check.sendingInputToArea2Textfiled();
		check.sendingInputToAreanearTextfiled();
		//check.selectStateDropdown();
		check.clickoncheckbox();
		check.clickonusethisAdress();
		check.verifyPaymentMethod1();
	
	}

}
