package practice;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genericUtility.ListenersImplementation.class)
public class TestNGPractice {
	
	@Test(priority = 1)
	public void shyluWakes() {
		// Assert.fail();
		System.out.println("Good Morning");
	}
	
	@Test(priority = 2, dependsOnMethods = {"shyluWakes"})
	public void shyluEats() {
		System.out.println("Shylu eats food");
	}
	
	@Test(priority = 3, invocationCount = 3)
	public void shyluPaints() {
		System.out.println("Shylu do paint");
	}
	
//	@Ignore
	@Test(priority = -2, enabled = false)
	public void shyluSleep() {
		System.out.println("Good Night");
	}

}