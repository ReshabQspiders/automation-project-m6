package com.practice;

import org.testng.annotations.Test;

public class TestClass2 extends SampleBaseClass {
	
	@Test
	public void testMethod2() throws InterruptedException {
		driver.get("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(3000);
		
	}

}
