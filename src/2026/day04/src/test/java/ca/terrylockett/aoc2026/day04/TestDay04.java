package ca.terrylockett.aoc2026.day04;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay04 {

	static final String TEST_FILE_NAME = "test-input.txt";
	static final String TEST_FILE_NAME2 = "test-input2.txt";

	static String testInput = "";
	static String testInput2 = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
		testInput2 = PuzzleInput.getInput(TEST_FILE_NAME2).orElseThrow();
	}

	@Test
	void testDay04part1() {
		assertEquals(16, Day04Runner.part1(testInput));
	}

	@Test
	void testDay04part2() {
		assertEquals(16, Day04Runner.part2(testInput2));
	}
}
