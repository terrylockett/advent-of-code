package ca.terrylockett.aoc2015.day09;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestDay09 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	static final Map<String, Integer> EXPECTED_MAP = new HashMap<>(Map.of("London", 0, "Dublin", 1, "Belfast", 2));

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay09part1() {
		assertEquals(605, Day09Runner.part1(testInput));
	}

	@Test
	void testDay09part2() {
		assertEquals(982, Day09Runner.part2(testInput));
	}

	@Test
	void testParseCitiesMap() {
		Map<String, Integer> actual = Day09Runner.parseCitiesMap(testInput);
		assertEquals(EXPECTED_MAP, actual);
	}

	@Test
	void testBuildMatrix() {
		var expected = new int[][]{{0, 464, 518}, {464, 0, 141}, {518, 141, 0},};
		int[][] actual = Day09Runner.parseInput(testInput);

		assertArrayEquals(expected, actual);
	}
}
