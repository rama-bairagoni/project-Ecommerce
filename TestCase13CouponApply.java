package module1package.Amazon2Project;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners//(ListnerLogic.class)
public class TestCase13CouponApply extends BaseClass
{
@Test//(retryAnalyzer=RetryLogic.class)
public void VerifyCouponCodeToApply()
{
	CouponCodePage coupon=new CouponCodePage(driver);
	coupon.VerifySearchfieldToEnter();
	coupon.VerifyCouponIsDisplaying();
	coupon.searchProductWithCoupon();
	
	coupon.clickingOnCouponcheckobox();
}
}
