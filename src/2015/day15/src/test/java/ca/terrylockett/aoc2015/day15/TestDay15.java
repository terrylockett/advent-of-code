package ca.terrylockett.aoc2015.day15;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay15 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay15part1() {
		assertEquals(62842880, Day15Runner.part1(testInput));
	}

	@Test
	void testDay15part2() {
		assertEquals(57600000, Day15Runner.part2(testInput));
	}
}
