package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


//@Listeners(ListnerLogic.class)
public class TestCase12PayementMethodsAll extends BaseClass
{
 @Test//(retryAnalyzer=RetryLogic.class)
 public void checkingEachPayemntMethod() 
 {
	 PayementPage payement=new PayementPage(driver);
	 payement.verifingSearchtextfieldToEnter();
	 payement.verifingProductIsAddedToCart();
	 payement.verifingProductIsGoingToCart();
	 payement.ProductIsGoingToProccedtoPay();
	 payement.un();
	 payement.cnt();
	 payement.pwd();
	 payement.signinb();
	 payement.verifyPaymentMethod1();
	 payement.verifyPaymentMethod2();
	 payement.verifyPaymentMethod3();
	 payement.verifyPaymentMethod4();
	// payement.verifyPaymentMethod5();
 }
}
