package ca.terrylockett.aoc2026.day05;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day05Runner {

	static final String INPUT_FILE_NAME = "input.txt";
	static final Pattern INS_PAT = Pattern.compile("\\[([a-z0-9*\\/\\->]+)\\](?:\\s|$)");

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day05 part1: " + part1(input));
		System.out.println("2026 day05 part2: " + part2(input));
	}

	static int part1(String input) {
		List<String> instructions = getInstructions(input);

		Set<Integer> reachableNumbers = new HashSet<>();
		int startingClockValue = 0;

		dfsPt1(1, startingClockValue, instructions, reachableNumbers);

		return reachableNumbers.stream().mapToInt(Integer::intValue).sum();
	}

	static int part2(String input) {
		List<String> instructions = getInstructions(input);

		Set<Integer> reachableNumbers = new HashSet<>();
		int startingClockValue = 0;

		dfsPt2(startingClockValue, instructions, reachableNumbers);

		return reachableNumbers.stream().mapToInt(Integer::intValue).sum();
	}

	static void dfsPt1(int depth, int clockValue, List<String> instructions, Set<Integer> reachableNumbers) {
		reachableNumbers.add(clockValue);
		if (depth >= 4) {
			return;
		}

		for (String ins : instructions) {
			int newClock = makeMove(clockValue, ins);
			dfsPt1(depth + 1, newClock, instructions, reachableNumbers);
		}
	}

	static void dfsPt2(int clockValue, List<String> instructions, Set<Integer> reachableNumbers) {
		if (clockValue > 9999 || reachableNumbers.contains(clockValue)) {
			return;
		}
		reachableNumbers.add(clockValue);

		for (String ins : instructions) {
			int newClock = makeMove(clockValue, ins);
			dfsPt2(newClock, instructions, reachableNumbers);
		}
	}

	// This be nasty
	static Integer makeMove(int clockValue, String instruction) {

		int newValue;

		if (instruction.equals("oct")) {
			newValue = Integer.parseInt(Integer.toOctalString(clockValue));

		} else if (instruction.equals("bksp")) {
			String clockStr = String.valueOf(clockValue);
			if (clockStr.length() == 1) {
				newValue = 0;
			} else {
				String newStr = clockStr.substring(0, clockStr.length() - 1);
				newValue = Integer.parseInt(newStr);
			}

		} else if (instruction.contains("->")) {
			var tokens = instruction.split("->");
			String src = tokens[0];
			String target = tokens[1];

			String newStr = String.valueOf(clockValue).replaceAll(src, target);
			newValue = Integer.parseInt(newStr);

		} else if (instruction.contains("*")) {
			int mul = Integer.parseInt(instruction.substring(1));
			newValue = clockValue * mul;

		} else if (instruction.contains("/")) {
			int div = Integer.parseInt(instruction.substring(1));
			newValue = clockValue / div;

		} else {
			// append
			newValue = Integer.parseInt(clockValue + instruction);
		}

		return newValue;
	}

	/// Get the instructions as strings.\
	/// Examples: `9`, `*9`, `/9`, `1->8`, `oct`, or `bksp`
	private static List<String> getInstructions(String input) {
		input = input.lines().findFirst().orElseThrow();
		Matcher m = INS_PAT.matcher(input);

		List<String> instructions = new ArrayList<>();
		while (m.find()) {
			String ins = m.group(1);
			instructions.add(ins);
		}
		return instructions;
	}
}
