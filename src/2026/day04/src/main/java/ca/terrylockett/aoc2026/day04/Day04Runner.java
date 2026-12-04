package ca.terrylockett.aoc2026.day04;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.List;
import java.util.stream.Collectors;

public class Day04Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day04 part1: " + part1(input));
		// System.out.println("2026 day04 part2: " + part2(input));
	}

	static int part1(String input) {
		int count = 0;
		List<String> lines = input.lines().collect(Collectors.toList());

		for (String line : lines) {
			count += findSmallestBarcodeCost(line);
		}

		return count;
	}

	static int findSmallestBarcodeCost(String line) {
		// remove trailing wildcards (aka ?)
		String trimmedLine = line.replaceAll("\\?+$", "");

		for (int placeValue = 1; placeValue <= line.length(); placeValue++) {
			if (isPlaceValueValidRepeatPoint(trimmedLine, placeValue)) {
				return placeValue;
			}
		}

		return line.length();
	}

	static boolean isPlaceValueValidRepeatPoint(String line, int placeValue) {
		for (int startIdx = 0; startIdx < placeValue; startIdx++) {

			Character foundColor = null;
			for (int i = startIdx; i < line.length(); i += placeValue) {
				char token = line.charAt(i);
				if (token == '?') {
					continue;
				}
				if (null != foundColor && token != foundColor) {
					// Found conflict. move along.
					return false;
				}
				foundColor = token;
			}
		}
		return true;
	}
}
