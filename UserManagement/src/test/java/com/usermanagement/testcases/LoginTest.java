package com.usermanagement.testcases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.usermanagement.base.BaseTest;

public class LoginTest extends BaseTest {
	
	@Test
	public void validLogin() {
		loginpg.checkCreateLink();
		boolean checkUsnTf = loginpg.checkUsnTf();
		Assert.assertTrue(checkUsnTf);
		Reporter.log("checkUsnTf TC is pass",true);
		
		boolean checkPwdTf = loginpg.checkPwdTf();
		Assert.assertTrue(checkPwdTf);
		Reporter.log("checkPwdTf TC is pass",true);
		
		boolean checkLoginBtn = loginpg.checkLoginBtn();
		Assert.assertTrue(checkLoginBtn);
		Reporter.log("checkLoginBtn TC is pass",true);
	}

}
