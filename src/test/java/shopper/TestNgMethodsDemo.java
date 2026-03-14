package shopper;

import org.testng.annotations.Test;

public class TestNgMethodsDemo {

	@Test
	public void test1() {
		System.out.println("Test 1 Login");
	}
	@Test(dependsOnMethods = "test3",invocationCount = (5))
	public void test2() {
		System.out.println("Test 2");
	}
	@Test
	public void test3() {
		System.out.println("Test 3");
	}
	
}
