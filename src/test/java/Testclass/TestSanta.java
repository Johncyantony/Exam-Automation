package Testclass;

import org.testng.annotations.Test;

import SantaBaseclass.Baseclass;
import pageclass.Santapage;

public class TestSanta extends Baseclass{
	
	@Test
	public void testverify()
	{
		santa.scrollfunction();
		santa.courseclick();
		santa.logopresent();
		santa.title();
		
	}

}
