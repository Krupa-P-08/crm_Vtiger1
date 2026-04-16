package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {
	@Test
	public void strictLevelComparison() {
		String expectedName = "Ramu";
		String actualName = "Ramu";
		System.out.println("Hard Assertion starts");
		Assert.assertEquals(actualName, expectedName);
		Assert.assertEquals(actualName.equals(expectedName), true);
		System.out.println("Hard Assertion mid");
		Assert.assertFalse(actualName.equals(expectedName));
		Assert.assertTrue(actualName.equals(expectedName));
		System.out.println("Hard Assertion ends");
	
	}
}
