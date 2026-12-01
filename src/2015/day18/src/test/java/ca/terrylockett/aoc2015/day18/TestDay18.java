package ca.terrylockett.aoc2015.day18;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay18 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay18part1() {
		assertEquals(4, Day18Runner.part1(testInput, 4));
	}

	@Test
	void testDay18part2() {
		assertEquals(17, Day18Runner.part2(testInput, 5));
	}
}
