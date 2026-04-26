package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	// ========== Q1 Addition Tests ==========
	
	@Test
	public void testQ1AdditionValidNumbers() {
		double result = MathQuestionService.q1Addition("5", "3");
		Assert.assertEquals(8.0, result, 0.001);
	}
	
	@Test
	public void testQ1AdditionWithDecimals() {
		double result = MathQuestionService.q1Addition("2.5", "3.7");
		Assert.assertEquals(6.2, result, 0.001);
	}
	
	@Test
	public void testQ1AdditionWithNegativeNumbers() {
		double result = MathQuestionService.q1Addition("-5", "10");
		Assert.assertEquals(5.0, result, 0.001);
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ1AdditionNumber1Empty() {
		MathQuestionService.q1Addition("", "2");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ1AdditionNumber2Empty() {
		MathQuestionService.q1Addition("2", "");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ1AdditionBothEmpty() {
		MathQuestionService.q1Addition("", "");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ1AdditionNullValues() {
		MathQuestionService.q1Addition(null, "2");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ1AdditionInvalidCharacters() {
		MathQuestionService.q1Addition("abc", "2");
	}
	
	// ========== Q2 Subtraction Tests ==========
	
	@Test
	public void testQ2SubtractionValidNumbers() {
		double result = MathQuestionService.q2Subtraction("10", "3");
		Assert.assertEquals(7.0, result, 0.001);
	}
	
	@Test
	public void testQ2SubtractionWithDecimals() {
		double result = MathQuestionService.q2Subtraction("5.5", "2.2");
		Assert.assertEquals(3.3, result, 0.001);
	}
	
	@Test
	public void testQ2SubtractionWithNegativeResult() {
		double result = MathQuestionService.q2Subtraction("3", "10");
		Assert.assertEquals(-7.0, result, 0.001);
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ2SubtractionNumber1Empty() {
		MathQuestionService.q2Subtraction("", "5");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ2SubtractionNumber2Empty() {
		MathQuestionService.q2Subtraction("10", "");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ2SubtractionInvalidInput() {
		MathQuestionService.q2Subtraction("xyz", "5");
	}
	
	// ========== Q3 Multiplication Tests ==========
	
	@Test
	public void testQ3MultiplicationValidNumbers() {
		double result = MathQuestionService.q3Multiplication("4", "5");
		Assert.assertEquals(20.0, result, 0.001);
	}
	
	@Test
	public void testQ3MultiplicationWithDecimals() {
		double result = MathQuestionService.q3Multiplication("2.5", "4");
		Assert.assertEquals(10.0, result, 0.001);
	}
	
	@Test
	public void testQ3MultiplicationWithZero() {
		double result = MathQuestionService.q3Multiplication("0", "10");
		Assert.assertEquals(0.0, result, 0.001);
	}
	
	@Test
	public void testQ3MultiplicationWithNegative() {
		double result = MathQuestionService.q3Multiplication("-3", "4");
		Assert.assertEquals(-12.0, result, 0.001);
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ3MultiplicationNumber1Empty() {
		MathQuestionService.q3Multiplication("", "5");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ3MultiplicationNumber2Empty() {
		MathQuestionService.q3Multiplication("5", "");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ3MultiplicationBothEmpty() {
		MathQuestionService.q3Multiplication("", "");
	}
	
	@Test(expected = NumberFormatException.class)
	public void testQ3MultiplicationInvalidInput() {
		MathQuestionService.q3Multiplication("abc", "5");
	}
}