package com.practice;

import org.testng.annotations.Test;

public class HelperAttributes {
	@Test
	void testMethodA() {
		System.out.println("testMethodA");
	}
	@Test(alwaysRun = true,dependsOnMethods = "testMethodA")
	void testMethodB() {
		System.out.println("testMethodB");
	}
	@Test(alwaysRun = true,dependsOnMethods = "testMethodA")
	void testMethodC() {
		System.out.println("testMethodC");
	}

}
