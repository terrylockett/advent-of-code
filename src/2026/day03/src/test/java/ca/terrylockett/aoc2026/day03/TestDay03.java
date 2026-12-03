package ca.terrylockett.aoc2026.day03;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay03 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay03part1() {
		assertEquals(1, Day03Runner.part1(INPUT_ONE_SQUARE));
		assertEquals(2, Day03Runner.part1(INPUT_TWO_SQUARE));
		assertEquals(2, Day03Runner.part1(INPUT_TWO_SQUARE2));
		assertEquals(30, Day03Runner.part1(INPUT_THIRTY_SQUARE));
		assertEquals(5, Day03Runner.part1(testInput));
	}

	@Test
	void testDay03part2() {
		assertEquals(1, Day03Runner.part2(P2_1_SQUARE));
		assertEquals(1, Day03Runner.part2(P1_1_SQUARE2));
		assertEquals(6, Day03Runner.part2(P2_6_square));
		assertEquals(6, Day03Runner.part2(P2_6_SQUARE2));
	}

	//super readable tests... thanks linter.. stupid java 11 with no multiline string.
	static final String P2_1_SQUARE = "..#..\n" + ".....\n" + "#...#\n" + ".....\n" + "..#..\n";

	static final String P1_1_SQUARE2 = "....#..\n" + ".......\n" + "#......\n" + ".......\n" + "......#\n" + ".......\n"
			+ "..#....\n";

	static final String P2_6_square = "#..#..#\n" + ".......\n" + ".......\n" + "#..#..#\n" + ".......\n" + ".......\n"
			+ "#..#..#\n";

	static final String P2_6_SQUARE2 = "..#....\n" + "....#..\n" + ".#....#\n" + "...#...\n" + "#....#.\n" + "..#....\n"
			+ "....#..\n";

	static final String INPUT_ONE_SQUARE = ".....\n" + ".....\n" + ".##..\n" + ".##..\n" + ".....\n";

	static final String INPUT_TWO_SQUARE = "#..#\n" + ".##.\n" + ".##.\n" + "#..#\n";

	static final String INPUT_TWO_SQUARE2 = ".##..\n" + ".##.#\n" + ".....\n" + "#.##.\n" + "..##.\n";

	static final String INPUT_THIRTY_SQUARE = "#####\n" + "#####\n" + "#####\n" + "#####\n" + "#####\n";

}