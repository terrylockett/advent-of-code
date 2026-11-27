package ca.terrylockett.aoc2021.day04;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay04 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay04part1() throws Exception {
		assertEquals(4512, Day04Runner.part01(testInput));
	}

	@Test
	void testDay04part2() throws Exception {
		assertEquals(1924, Day04Runner.part02(testInput));
	}

	@Test
	void testParseDrawNumbers() {
		List<Integer> exp = List.of(7, 4, 9, 5, 11, 17, 23, 2, 0, 14, 21, 24, 10, 16, 13, 6, 15, 25, 12, 22, 18, 20, 8,
				19, 3, 26, 1);
		List<Integer> nums = Day04Runner.getDrawNumbers(testInput);
		assertEquals(27, nums.size());

		assertEquals(exp, nums);
	}

	@Test
	void testParseBingCards() {
		List<BingoCard> actualBingoCards = Day04Runner.parseBingCards(testInput);

		assertEquals(3, actualBingoCards.size());
	}

}
