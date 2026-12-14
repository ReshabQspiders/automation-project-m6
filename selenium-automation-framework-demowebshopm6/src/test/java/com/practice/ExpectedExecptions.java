package com.practice;

import org.testng.annotations.Test;

public class ExpectedExecptions {
	@Test (expectedExceptions = ArithmeticException.class)
	void test() {
		int a=1;
		int b=0;
		int div=a/b;
		System.out.println(div);
	}

}
