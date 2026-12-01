package ca.terrylockett.aoc2015.day17;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay17 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay17part1() {
		assertEquals(4, Day17Runner.part1(testInput, 25));
	}

	@Test
	void testDay17part2() {
		assertEquals(3, Day17Runner.part2(testInput, 25));
	}
}
