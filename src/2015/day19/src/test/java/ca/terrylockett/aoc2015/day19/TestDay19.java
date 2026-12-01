package ca.terrylockett.aoc2015.day19;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay19 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";
	static String testInput2 = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
		testInput2 = PuzzleInput.getInput("test-input2.txt").orElseThrow();
	}

	@Test
	void testDay19part1() {
		assertEquals(4, Day19Runner.part1(testInput));
	}

	@Test
	void testDay19part2() {
		assertEquals(3, Day19Runner.part2(testInput));
		assertEquals(6, Day19Runner.part2(testInput2));
	}
}
