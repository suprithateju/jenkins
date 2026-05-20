package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
	
	@Test
	public void testAddition () {
		double num1=10;
		double num2=15;
		double expected=25.0;
		double actual=num1+num2;
		assertEquals(expected,actual,0.01);
	}
}