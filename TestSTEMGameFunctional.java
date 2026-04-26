package web.service;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.Assert.*;

public class TestSTEMGameFunctional {

	private WebDriver driver;
	private WebDriverWait wait;
	private String baseUrl = "http://127.0.0.1:8080";
	
	@Before
	public void setUp() {
		// Set ChromeDriver path 
		System.setProperty("webdriver.chrome.driver", "D:/chromedriver-win64/chromedriver.exe");
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		options.addArguments("--disable-dev-shm-usage");
		options.addArguments("--no-sandbox");
		
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		
		wait = new WebDriverWait(driver, 10);
	}
	
	@After
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
	
	// ========== HELPER METHODS ==========
	
	private void performSuccessfulLogin() {
		driver.get(baseUrl + "/login");
		
		WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		usernameField.sendKeys("ahsan");
		driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.urlContains("/q1"));
		System.out.println("Login successful, on Q1 page");
	}
	
	private void answerQ1Correctly() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("number1")));
		driver.findElement(By.id("number1")).sendKeys("5");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("8");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		wait.until(ExpectedConditions.urlContains("/q2"));
		System.out.println("Q1 answered correctly, on Q2 page");
	}
	
	private void answerQ2Correctly() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("number1")));
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number1")).sendKeys("10");
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.id("result")).sendKeys("6");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		wait.until(ExpectedConditions.urlContains("/q3"));
		System.out.println("Q2 answered correctly, on Q3 page");
	}
	
	private void answerQ3Correctly() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("number1")));
		driver.findElement(By.id("number1")).sendKeys("4");
		driver.findElement(By.id("number2")).sendKeys("5");
		driver.findElement(By.id("result")).sendKeys("20");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		System.out.println("Q3 answered correctly");
	}
	
	// ========== LOGIN FUNCTIONAL TESTS ==========
	
	@Test
	public void testSuccessfulLogin() {
		driver.get(baseUrl);
		
		WebElement loginLink = driver.findElement(By.linkText("Login"));
		loginLink.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		driver.findElement(By.id("username")).sendKeys("ahsan");
		driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.urlContains("/q1"));
		assertTrue(driver.getCurrentUrl().contains("/q1"));
	}
	
	@Test
	public void testFailedLogin() {
		driver.get(baseUrl + "/login");
		
		driver.findElement(By.id("username")).sendKeys("wronguser");
		driver.findElement(By.id("passwd")).sendKeys("wrongpass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Incorrect credentials')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/login"));
	}
	
	@Test
	public void testLoginWithEmptyCredentials() {
		driver.get(baseUrl + "/login");
		
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Incorrect credentials')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/login"));
	}
	
	// ========== Q1 (ADDITION) FUNCTIONAL TESTS ==========
	
	@Test
	public void testQ1CorrectAnswer() {
		performSuccessfulLogin();
		
		driver.findElement(By.id("number1")).sendKeys("5");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("8");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.urlContains("/q2"));
		assertTrue(driver.getCurrentUrl().contains("/q2"));
	}
	
	@Test
	public void testQ1WrongAnswer() {
		performSuccessfulLogin();
		
		driver.findElement(By.id("number1")).sendKeys("10");
		driver.findElement(By.id("number2")).sendKeys("5");
		driver.findElement(By.id("result")).sendKeys("5");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Wrong answer')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/q1"));
	}
	
	@Test
	public void testQ1EmptyNumberInputs() {
		performSuccessfulLogin();
		
		driver.findElement(By.id("number1")).sendKeys("");
		driver.findElement(By.id("number2")).sendKeys("");
		driver.findElement(By.id("result")).sendKeys("5");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'valid number')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/q1"));
	}
	
	@Test
	public void testQ1EmptyResult() {
		performSuccessfulLogin();
		
		driver.findElement(By.id("number1")).sendKeys("5");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Please enter your answer')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/q1"));
	}
	
	@Test
	public void testQ1InvalidCharactersInNumbers() {
		performSuccessfulLogin();
		
		driver.findElement(By.id("number1")).sendKeys("abc");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("5");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'valid numbers')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/q1"));
	}
	
	// ========== Q2 (SUBTRACTION) FUNCTIONAL TESTS ==========
	
	@Test
	public void testQ2CorrectAnswer() {
		performSuccessfulLogin();
		answerQ1Correctly();
		
		driver.findElement(By.id("number1")).sendKeys("10");
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).sendKeys("6");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.urlContains("/q3"));
		assertTrue(driver.getCurrentUrl().contains("/q3"));
	}
	
	@Test
	public void testQ2WrongAnswer() {
		performSuccessfulLogin();
		answerQ1Correctly();
		
		driver.findElement(By.id("number1")).sendKeys("10");
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).sendKeys("5");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Wrong answer')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/q2"));
	}
	
	// NEW TEST: Q2 Empty Inputs Test
	@Test
	public void testQ2EmptyInputs() {
		System.out.println("=== Testing Q2 Empty Inputs ===");
		performSuccessfulLogin();
		answerQ1Correctly();
		
		// Submit form with empty fields
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Verify error message about valid numbers
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'valid numbers')]")));
		
		assertTrue("Should show error for empty inputs on Q2", 
				driver.getCurrentUrl().contains("/q2"));
		System.out.println("Q2 Empty inputs test passed");
	}
	
	// ========== Q3 (MULTIPLICATION) FUNCTIONAL TESTS ==========
	
	@Test
	public void testQ3CorrectAnswer() {
		performSuccessfulLogin();
		answerQ1Correctly();
		answerQ2Correctly();
		
		answerQ3Correctly();
		
		wait.until(ExpectedConditions.urlContains("/complete"));
		assertTrue(driver.getCurrentUrl().contains("/complete"));
	}
	
	@Test
	public void testQ3WrongAnswer() {
		performSuccessfulLogin();
		answerQ1Correctly();
		answerQ2Correctly();
		
		driver.findElement(By.id("number1")).sendKeys("4");
		driver.findElement(By.id("number2")).sendKeys("5");
		driver.findElement(By.id("result")).sendKeys("10");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Wrong answer')]")));
		
		assertTrue(driver.getCurrentUrl().contains("/q3"));
	}
	
	// NEW TEST: Q3 Empty Inputs Test
	@Test
	public void testQ3EmptyInputs() {
		System.out.println("=== Testing Q3 Empty Inputs ===");
		performSuccessfulLogin();
		answerQ1Correctly();
		answerQ2Correctly();
		
		// Submit form with empty number fields
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Verify error message about valid numbers
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'valid numbers')]")));
		
		assertTrue("Should show error for empty inputs on Q3", 
				driver.getCurrentUrl().contains("/q3"));
		System.out.println("Q3 Empty inputs test passed");
	}
	
	// NEW TEST: Q3 Empty Result Only
	@Test
	public void testQ3EmptyResult() {
		System.out.println("=== Testing Q3 Empty Result ===");
		performSuccessfulLogin();
		answerQ1Correctly();
		answerQ2Correctly();
		
		// Fill numbers but leave result empty
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number1")).sendKeys("4");
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("number2")).sendKeys("5");
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.id("result")).sendKeys("");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Verify error message to enter answer
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Please enter your answer')]")));
		
		assertTrue("Should show error for empty result on Q3", 
				driver.getCurrentUrl().contains("/q3"));
		System.out.println("Q3 Empty result test passed");
	}
	
	// NEW TEST: Q3 Invalid Characters
	@Test
	public void testQ3InvalidCharacters() {
		System.out.println("=== Testing Q3 Invalid Characters ===");
		performSuccessfulLogin();
		answerQ1Correctly();
		answerQ2Correctly();
		
		// Enter invalid characters in number fields
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number1")).sendKeys("abc");
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("number2")).sendKeys("5");
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.id("result")).sendKeys("0");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Verify error message about valid numbers
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'valid numbers')]")));
		
		assertTrue("Should show error for invalid characters on Q3", 
				driver.getCurrentUrl().contains("/q3"));
		System.out.println("Q3 Invalid characters test passed");
	}
	
	// ========== COMPLETE FLOW / SEQUENCE TESTS ==========
	
	@Test
	public void testCompleteFlowAllCorrectAnswers() {
		performSuccessfulLogin();
		answerQ1Correctly();
		answerQ2Correctly();
		answerQ3Correctly();
		
		wait.until(ExpectedConditions.urlContains("/complete"));
		assertTrue(driver.getCurrentUrl().contains("/complete"));
		
		WebElement successMsg = driver.findElement(By.xpath("//h2[contains(text(), 'Congratulations')]"));
		assertTrue(successMsg.isDisplayed());
	}
	
	@Test
	public void testCompleteFlowWithRetryAfterWrongAnswer() {
		System.out.println("=== Starting testCompleteFlowWithRetryAfterWrongAnswer ===");
		
		performSuccessfulLogin();
		
		// Q1 Correct (5 + 3 = 8)
		System.out.println("Step 1: Answering Q1 correctly");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("number1")));
		driver.findElement(By.id("number1")).sendKeys("5");
		driver.findElement(By.id("number2")).sendKeys("3");
		driver.findElement(By.id("result")).sendKeys("8");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Wait for Q2
		wait.until(ExpectedConditions.urlContains("/q2"));
		System.out.println("Step 2: On Q2 page - URL: " + driver.getCurrentUrl());
		
		// Q2 Wrong answer (10 - 4 = 6, but entering 5)
		System.out.println("Step 3: Answering Q2 WRONG (entering 5 instead of 6)");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("number1")));
		
		// Clear all fields first
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number1")).sendKeys("10");
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.id("result")).sendKeys("5"); // Wrong answer
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Verify error message on Q2
		System.out.println("Step 4: Waiting for error message on Q2");
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Wrong answer')]")));
		System.out.println("Step 5: Error message displayed - URL: " + driver.getCurrentUrl());
		assertTrue("Should still be on Q2 page", driver.getCurrentUrl().contains("/q2"));
		
		// Retry Q2 with correct answer (6)
		System.out.println("Step 6: Retrying Q2 with CORRECT answer (6)");
		
		// IMPORTANT: Clear the result field and enter correct answer
		WebElement resultField = driver.findElement(By.id("result"));
		resultField.clear();
		resultField.sendKeys("6");
		
		// Also make sure number fields are correct (they should be, but clear and re-enter to be safe)
		WebElement num1Field = driver.findElement(By.id("number1"));
		WebElement num2Field = driver.findElement(By.id("number2"));
		
		String currentNum1 = num1Field.getAttribute("value");
		String currentNum2 = num2Field.getAttribute("value");
		
		System.out.println("Current values - Number1: '" + currentNum1 + "', Number2: '" + currentNum2 + "'");
		
		// If fields are empty or wrong, re-enter them
		if (!"10".equals(currentNum1)) {
			num1Field.clear();
			num1Field.sendKeys("10");
		}
		if (!"4".equals(currentNum2)) {
			num2Field.clear();
			num2Field.sendKeys("4");
		}
		
		// Submit again
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Should go to Q3
		System.out.println("Step 7: Waiting for redirect to Q3");
		try {
			wait.until(ExpectedConditions.urlContains("/q3"));
			System.out.println("Step 8: On Q3 page - URL: " + driver.getCurrentUrl());
			assertTrue("Should go to Q3 after correct Q2", driver.getCurrentUrl().contains("/q3"));
		} catch (Exception e) {
			System.out.println("ERROR: Still on page: " + driver.getCurrentUrl());
			System.out.println("Page source: " + driver.getPageSource());
			throw e;
		}
		
		// Q3 Correct (4 × 5 = 20)
		System.out.println("Step 9: Answering Q3 correctly");
		driver.findElement(By.id("number1")).sendKeys("4");
		driver.findElement(By.id("number2")).sendKeys("5");
		driver.findElement(By.id("result")).sendKeys("20");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Should reach completion
		System.out.println("Step 10: Waiting for completion page");
		wait.until(ExpectedConditions.urlContains("/complete"));
		System.out.println("Step 11: On Complete page - URL: " + driver.getCurrentUrl());
		assertTrue("Should reach completion after retry", driver.getCurrentUrl().contains("/complete"));
		
		System.out.println("=== Test completed successfully ===");
	}
	
	// ========== ADDITIONAL EDGE CASE TESTS ==========
	
	@Test
	public void testQ2EmptyResult() {
		System.out.println("=== Testing Q2 Empty Result ===");
		performSuccessfulLogin();
		answerQ1Correctly();
		
		// Fill numbers but leave result empty
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number1")).sendKeys("10");
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.id("result")).sendKeys("");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Verify error message to enter answer
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'Please enter your answer')]")));
		
		assertTrue("Should show error for empty result on Q2", 
				driver.getCurrentUrl().contains("/q2"));
		System.out.println("Q2 Empty result test passed");
	}
	
	@Test
	public void testQ2InvalidCharacters() {
		System.out.println("=== Testing Q2 Invalid Characters ===");
		performSuccessfulLogin();
		answerQ1Correctly();
		
		// Enter invalid characters
		driver.findElement(By.id("number1")).clear();
		driver.findElement(By.id("number1")).sendKeys("xyz");
		driver.findElement(By.id("number2")).clear();
		driver.findElement(By.id("number2")).sendKeys("4");
		driver.findElement(By.id("result")).clear();
		driver.findElement(By.id("result")).sendKeys("6");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		// Verify error message
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(text(), 'valid numbers')]")));
		
		assertTrue("Should show error for invalid characters on Q2", 
				driver.getCurrentUrl().contains("/q2"));
		System.out.println("Q2 Invalid characters test passed");
	}
}