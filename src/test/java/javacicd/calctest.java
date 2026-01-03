package javacicd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class calctest {
	
	@Test
	public void addtest()
	{
		Calc obj = new Calc();
		
		
		int num1=10;
		int num2=20;
		int result = obj.add(num1, num2);
		
		
        assertEquals(30, result);
        
        System.out.println("add method executes correctly for   the inputs " + num1 + " and "+num2);
    

		
	}
	


}
