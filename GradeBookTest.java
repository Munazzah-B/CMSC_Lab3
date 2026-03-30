import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTest {
	
	//creating two objects to hold 5 scores:
	GradeBook gradeBook1;
	GradeBook gradeBook2;

	@BeforeEach
	void setUp() throws Exception {
		
		//Task 3: holding 5 scores:
		gradeBook1 = new GradeBook(5);
		gradeBook2 = new GradeBook(5);
		
		//adding scores to gradeBook1
		gradeBook1.addScore(85.0);
		gradeBook1.addScore(95.5);
		gradeBook1.addScore(70.5);

		//adding scores to gradeBook2
		gradeBook2.addScore(60.0);
		gradeBook2.addScore(55.9);
		gradeBook2.addScore(90.0);
		
	}

	@AfterEach
	void tearDown() throws Exception {
		//setting objects to null
		gradeBook1 = null;
		gradeBook2 = null;
	}
	

	@Test
	void testAddScore() {
		assertTrue(gradeBook1.toString().equals("85.0 95.5 70.5"));
		
		assertTrue(gradeBook2.toString().equals("60.0 55.9 90.0"));
		
		//compare scoreSize
		
		assertEquals(3, gradeBook1.getScore());
		assertEquals(3, gradeBook2.getScore());
	}

	@Test
	void testGetScore() {
		//testing if my created method works
		
		assertEquals(3, gradeBook1.getScore());
		assertEquals(3, gradeBook2.getScore());

	}

	@Test
	void testToString() {
		//testing if my created method works
		assertEquals("85.0 95.5 70.5", gradeBook1.toString());
		assertEquals("60.0 55.9 90.0", gradeBook2.toString());

	}

	@Test
	void testSum() {
		//Task 4: 
		//gradeBook1 total score is 251.0
		//gradeBook2 total score is 205.9
		//0.001 for precision
		assertEquals(251.0, gradeBook1.sum(),0.0001);
		assertEquals(205.9, gradeBook2.sum(),0.0001);

	}

	@Test
	void testMinimum() {
		//gradeBook1 minimum is  70.5
		//gradeBook2 minimum is 55.9
		assertEquals(70.5, gradeBook1.minimum(), 0.001);
		assertEquals(55.9, gradeBook2.minimum(), 0.001);

	}

	@Test
	void testFinalScore() {
		//gradeBook1 final score: 251.0 - 70.5 = 180.5
		//gradeBook2 final score: 150
		assertEquals(180.5, gradeBook1.finalScore());
		assertEquals(150, gradeBook2.finalScore());

	}

}
