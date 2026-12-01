package ca.terrylockett.aoc2015.day19;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Day19Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day19 part1: " + part1(input));
		System.out.println("2015 day19 part2: " + part2(input));
	}
	static int part1(String input) {
		String bigStr = getBigStr(input);
		List<Instruction> instructions = getPuzzleMutations(input);

		Set<String> mutations = new HashSet<>();
		for (Instruction instruction : instructions) {
			Matcher m = Pattern.compile(instruction.source).matcher(bigStr);
			while (m.find()) {
				String tmp = bigStr.substring(0, m.start()) + instruction.target + bigStr.substring(m.end());
				mutations.add(tmp);
			}
		}

		return mutations.size();
	}

	static int part2(String input) {
		String bigStr = getBigStr(input);
		List<Instruction> instructions = getPuzzleMutations(input);
		instructions.sort((o1, o2) -> Integer.compare(o2.target.length(), o1.target.length()));

		Integer result = search(instructions, "e", bigStr, new ArrayList<>());
		if (null == result) {
			throw new RuntimeException("Result was null!");
		}

		return result;
	}

	private static Integer search(List<Instruction> instructions, String target, String currentStr,
			List<Instruction> currentMuts) {
		if (currentStr.equals(target)) {
			return currentMuts.size();
		}

		for (Instruction instruction : instructions) {
			if (!currentStr.contains(instruction.target)) {
				// instruction pat not in current string
				continue;
			}

			Matcher m = Pattern.compile(instruction.target).matcher(currentStr);
			while (m.find()) {
				String tmpStr = currentStr.substring(0, m.start()) + instruction.source + currentStr.substring(m.end());

				currentMuts.add(instruction);
				Integer res = search(instructions, target, tmpStr, currentMuts);
				if (null != res) {
					return res;
				}
				currentMuts.remove(instruction);
			}
		}

		return null;
	}

	static class Instruction {
		final String source;
		final String target;
		public Instruction(String source, String target) {
			this.source = source;
			this.target = target;
		}
	}

	static List<Instruction> getPuzzleMutations(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());

		List<Instruction> instructions = new ArrayList<>();
		for (String line : lines) {
			if (!line.contains("=>")) {
				continue;
			}
			var tokens = line.split(" => ");
			instructions.add(new Instruction(tokens[0], tokens[1]));
		}
		return instructions;
	}

	static String getBigStr(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());
		return lines.get(lines.size() - 1);
	}
}
