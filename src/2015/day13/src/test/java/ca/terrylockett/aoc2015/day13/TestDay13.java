package ca.terrylockett.aoc2015.day13;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay13 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay13part1() throws Exception {
		assertEquals(330, Day13Runner.part1(testInput));
	}

	// @Test
	// void testDay13part2() {
	// assertEquals(330, Day13Runner.part1(testInput));
	// }
}
