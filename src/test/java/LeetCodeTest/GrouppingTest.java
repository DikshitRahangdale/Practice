package LeetCodeTest;

import org.testng.annotations.Test;

public class GrouppingTest {
	
	@Test(groups = { "Smoke", "Sanity" })
	public void f() {
		System.out.println("Smoke and Sanity ");
	}

	@Test(groups="Retesting")
   public void restesting() {
	   System.out.println("Retesting");
	  }

	@Test(groups="Test")
  public void test() {
	  System.out.println("Test");
	  }
}
