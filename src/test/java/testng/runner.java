package testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class runner {

	@Test
	private void tc1() {

		System.out.println("Test - 11");
	}
	@Test
	private void tc2() {

		System.out.println("Test - 22");
	}

	@Test
	private void tc3() {

		Assert.assertTrue(false);

		System.out.println("Test - 33");
	}

	@Test
	private void tc4() {

		System.out.println("Test - 44");
	}

	@Test
	private void tc5() {

		System.out.println("Test - 55");
	}

	@Test
	private void tc6() {
		
		Assert.assertTrue(false);

		System.out.println("Test - 66");
	}

	
	
}
