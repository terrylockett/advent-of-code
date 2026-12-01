package ca.terrylockett.aoc2015.day19;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Day19Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day19 part1: " + part1(input));
		//System.out.println("2015 day19 part2: " + part2(input));
	}
	
	static int part1(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());

		String bigStr = lines.get(lines.size() - 1);
		List<Instruction> instructions =new ArrayList<>();
		for (String line : lines) {
			if (!line.contains("=>")) {
				continue;
			}
			var tokens = line.split(" => ");
			instructions.add(new Instruction(tokens[0], tokens[1]));
		}
		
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
	
	static class Instruction {
		final String source;
		final String target;
		public  Instruction(String source, String target) {
			this.source = source;
			this.target = target;
		}
	}
}
