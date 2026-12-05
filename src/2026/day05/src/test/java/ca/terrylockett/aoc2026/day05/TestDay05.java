package ca.terrylockett.aoc2026.day05;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay05 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay05part1() {
		assertEquals(4268, Day05Runner.part1(testInput));
	}

	@Test
	void testDay05part2() {
		assertEquals(35332647, Day05Runner.part2(testInput));
	}

	@Test
	void testMakeMoveOctal() {
		assertEquals(173, Day05Runner.makeMove(123, "oct"));
		assertEquals(255, Day05Runner.makeMove(173, "oct"));
	}
}
