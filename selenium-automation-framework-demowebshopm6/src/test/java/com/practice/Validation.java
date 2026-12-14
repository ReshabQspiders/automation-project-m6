package com.practice;

import org.testng.annotations.Test;

public class Validation {
	@Test
	void testMethod() {
		int a=10;
		int b=20;
		int sum=a+b;
		if (sum==10) {
			System.out.println("Correct");
		} else {
			System.out.println("incorrect");
		}
	}

}
