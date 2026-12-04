package ca.terrylockett.aoc2026.day04;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Day04Runner {

	static final String INPUT_FILE_NAME = "input.txt";
	private static final Pattern TRAILING_WILDCARDS = Pattern.compile("\\?+$");

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day04 part1: " + part1(input));
		System.out.println("2026 day04 part2: " + part2(input));
	}

	static int part1(String input) {
		int count = 0;
		List<String> lines = input.lines().collect(Collectors.toList());

		for (String line : lines) {
			count += findSmallestBarcodeCost(line);
		}

		return count;
	}

	static int part2(String input) {
		String fullBarcode = input.lines()
				.map(String::trim)
				.collect(Collectors.joining(""));

		return findSmallestBarcodeCost(fullBarcode);
	}

	static int findSmallestBarcodeCost(String line) {
		// remove trailing wildcards (aka ?)
		String trimmedLine = TRAILING_WILDCARDS.matcher(line).replaceAll("");

		for (int windowSize = 1; windowSize <= line.length(); windowSize++) {
			if (isValidWindowSize(trimmedLine, windowSize)) {
				return windowSize;
			}
		}

		return line.length();
	}

	static boolean isValidWindowSize(String line, int windowSize) {

		char[] seenChars = new char[windowSize];
		Arrays.fill(seenChars, '?');

		for (int windowStart = 0; windowStart < line.length(); windowStart += windowSize) {
			for (int i = 0; i < windowSize; i++) {
				int tokenIdx = windowStart + i;
				char currToken;
				if (tokenIdx >= line.length() || (currToken = line.charAt(tokenIdx)) == '?') {
					continue;
				}

				if (seenChars[i] != '?' && seenChars[i] != currToken) {
					// hit a conflict. this window size is no good.
					return false;
				}
				seenChars[i] = currToken;
			}
		}

		return true;
	}
}
