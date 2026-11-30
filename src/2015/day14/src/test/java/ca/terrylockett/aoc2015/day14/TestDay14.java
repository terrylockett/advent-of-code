package ca.terrylockett.aoc2015.day14;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay14 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay14part1() {
		assertEquals(1120, Day14Runner.part1(testInput, 1000));
	}

	@Test
	void testDay14part2() {
		
		assertEquals(139, Day14Runner.part2(testInput, 140));
		assertEquals(689, Day14Runner.part2(testInput, 1000));
	}
}
