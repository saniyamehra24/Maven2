package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HookStep {
	@Before
	public void setUp()
	{
		System.out.println("I will run first");
	}
	
	@After
	public void tearDown()
	{
		System.out.println("I will run at the end");
	}
}
