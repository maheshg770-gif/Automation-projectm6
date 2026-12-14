package com.practice;

import org.testng.annotations.Test;

public class InvocationCount {
	@Test(invocationCount = 5)
	void testMethod() {
		System.out.println("Executing Test Method");
	}
	@Test(timeOut = 3000)
	void testMethod1() throws InterruptedException {
		System.out.println("Executing Test Method1");
		Thread.sleep(4000);
	}
}
