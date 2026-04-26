package web.service;

public class MathQuestionService {

	/**
	 * Calculate Q1 result - Addition with input validation.
	 * @param number1
	 * @param number2
	 * @return result or throws NumberFormatException for invalid input
	 */
	public static double q1Addition(String number1, String number2) {
		// Validate inputs
		if (number1 == null || number1.trim().isEmpty()) {
			throw new NumberFormatException("First number cannot be empty");
		}
		if (number2 == null || number2.trim().isEmpty()) {
			throw new NumberFormatException("Second number cannot be empty");
		}
		
		double num1 = Double.valueOf(number1.trim());
		double num2 = Double.valueOf(number2.trim());
		double result = num1 + num2;
		return result;
	}
	
	/**
	 * Calculate Q2 result - Subtraction with input validation.
	 * @param number1
	 * @param number2
	 * @return result or throws NumberFormatException for invalid input
	 */
	public static double q2Subtraction(String number1, String number2) {
		// Validate inputs
		if (number1 == null || number1.trim().isEmpty()) {
			throw new NumberFormatException("First number cannot be empty");
		}
		if (number2 == null || number2.trim().isEmpty()) {
			throw new NumberFormatException("Second number cannot be empty");
		}
		
		double num1 = Double.valueOf(number1.trim());
		double num2 = Double.valueOf(number2.trim());
		double result = num1 - num2;
		return result;
	}
	
	/**
	 * Calculate Q3 result - Multiplication for grade 4-6 students.
	 * @param number1
	 * @param number2
	 * @return result or throws NumberFormatException for invalid input
	 */
	public static double q3Multiplication(String number1, String number2) {
		// Validate inputs
		if (number1 == null || number1.trim().isEmpty()) {
			throw new NumberFormatException("First number cannot be empty");
		}
		if (number2 == null || number2.trim().isEmpty()) {
			throw new NumberFormatException("Second number cannot be empty");
		}
		
		double num1 = Double.valueOf(number1.trim());
		double num2 = Double.valueOf(number2.trim());
		double result = num1 * num2;
		return result;
	}
}