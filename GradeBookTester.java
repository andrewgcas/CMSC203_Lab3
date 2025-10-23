import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTester {
	private GradeBook g1;
	private GradeBook g2;
	
	@BeforeEach
	void setUp() throws Exception {
		g1 = new GradeBook(5);
		g2 = new GradeBook(5);
		
		g1.addScore(50);
		g1.addScore(75);
		
		g2.addScore(50);
		g2.addScore(75);
	}

	@AfterEach
	void tearDown() throws Exception {
		g1=null;
		g2 = null;
	}

	
	
	@Test
	void testSum() {
		assertEquals(125, g1.sum(), .0001);
		assertEquals(125, g2.sum(), .0001);
		
	}
	
	@Test
	void testMinimum() {
		assertEquals(50, g1.minimum(), .0001);
		assertEquals(50, g2.minimum(), .0001);
	}
	
	@Test
	void addScoreTest() {
		assertTrue(g1.toString().equals("50.0 75.0"), "g1 should have '50.0 75.0'");
		assertTrue(g2.toString().equals("50.0 75.0"), "g2 should have '50.0 75.0");
		
		assertEquals(2,g1.getScoreSize(), "g1 should have 2 scores");
		assertEquals(2,g2.getScoreSize(), "g2 should have 2 scores");
	}

}
