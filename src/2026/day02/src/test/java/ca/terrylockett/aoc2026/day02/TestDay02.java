package ca.terrylockett.aoc2026.day02;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ca.terrylockett.aoc2026.day02.Day02Runner.Colour.*;
import static ca.terrylockett.aoc2026.day02.Day02Runner.*;

class TestDay02 {

	static final String TEST_FILE_NAME = "test-input.txt";

	static String testInput = "";

	@BeforeAll
	static void setup() {
		testInput = PuzzleInput.getInput(TEST_FILE_NAME).orElseThrow();
	}

	@Test
	void testDay02part1() {
		assertEquals(16, Day02Runner.part1("obbvb"));
		assertEquals(11, Day02Runner.part1("roygbv"));
		assertEquals(30, Day02Runner.part1("vbgyor"));
		assertEquals(35, Day02Runner.part1("vvvvvv"));
	}

	@Test
	void testDay02part2() {
		assertEquals(32, Day02Runner.part2("rybryb"));
		assertEquals(33, Day02Runner.part2("vrvbvg"));
	}

	@Test
	void testColorTravel() {
		assertEquals(RED, Colour.fromChar('r'));
		assertEquals(VIOLET, Colour.fromChar('v'));

		assertEquals(2, RED.travelDistance(YELLOW));
		assertEquals(4, YELLOW.travelDistance(RED));
		assertEquals(6, ORANGE.travelDistance(ORANGE));
		assertEquals(1, VIOLET.travelDistance(RED));
	}

	@Test
	void testSort() {
		var actual = toList("rybryb");
		sortTokens(actual);
		assertEquals(toList("rrbbyy"), actual);

		actual = toList("vrvbvg");
		sortTokens(actual);
		assertEquals(toList("rvvvbg"), actual);
	}

	private List<Character> toList(String input) {
		return  input.lines().findFirst().orElseThrow().chars().mapToObj(c -> (char) c).collect(Collectors.toList());
	}
}
