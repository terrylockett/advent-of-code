package ca.terrylockett.aoc2026.day01;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay01 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay01part1() {
		assertEquals(186276, Day01Runner.part1(testInput));
	}

	@Test
	void testDay01part02() {
		assertEquals(193050, Day01Runner.part2(testInput));
	}
}
