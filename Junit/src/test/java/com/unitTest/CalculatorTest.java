package com.unitTest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.unitTest.junitTest.Calculator;

public class CalculatorTest
{
	static Calculator calc=null;// = new Calculator();
	@BeforeAll
	public static void beforeTestMethod()
	{
		calc = new Calculator();
		System.out.println("Before");
	}
	
	@AfterEach
	public void afterTestMethod()
	{
		calc = new Calculator();
		System.out.println("After test");
	}
	
	@Test
	void testAddNumbers()
	{
		System.out.println("testAddNumbers");
		assertEquals(11, calc.addNumbers(6d, 5d));
	}
	
	@Test
	void testAddNumbersWrongResult()
	{
		System.out.println("testAddNumbersWrongResult");
		assertEquals(13, calc.addNumbers(6d, 5d),"result must be 11");
	}
	
}
