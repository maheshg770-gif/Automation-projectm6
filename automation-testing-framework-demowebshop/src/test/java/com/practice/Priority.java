package com.practice;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority = -2,enabled = true)
	void patientRegistration() {
		System.out.println("patientRegistration");
	}
	@Test(priority = -1,dependsOnMethods = "patientRegistration")
	void patientDiagnosys() {
		System.out.println("patientDiagnosys");
	}
	@Test(priority = 0,enabled = false,dependsOnMethods = "patientRegistration")
	void patientBloodTestLab() {
		System.out.println("patientBloodTestLab");
	}
	@Test(priority = 1,dependsOnMethods = "patientRegistration")
	void patientPrecription() {
		System.out.println("patientPrecription");
	}

}
