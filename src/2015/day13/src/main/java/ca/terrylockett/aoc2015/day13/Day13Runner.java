package ca.terrylockett.aoc2015.day13;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day13Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	static final Pattern PAT = Pattern.compile("(\\w+) would (\\w+) (\\d+) happiness units by sitting next to (\\w+).");

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day13 part1: " + part1(input));
		System.out.println("2015 day13 part2: " + part2(input));
	}

	static int part1(String input) throws Exception {
		List<String> names = getNames(input);
		int[][] neighborWeights = createNeighborWeights(input, names);
		List<List<String>> arrangements = createArrangements(names);

		return getLowestScore(arrangements, names, neighborWeights);
	}

	static int part2(String input) throws Exception {
		List<String> names = getNames(input);
		names.add("terrold"); // I got invited to the party!
		int[][] neighborWeights = createNeighborWeights(input, names);
		List<List<String>> arrangements = createArrangements(names);

		return getLowestScore(arrangements, names, neighborWeights);
	}

	private static int getLowestScore(List<List<String>> arrangements, List<String> names, int[][] neighborWeights) {
		int lowestScore = Integer.MIN_VALUE;
		for (List<String> arrangement : arrangements) {
			int score = 0;
			for (String name : arrangement) {
				int arrgIdx = arrangement.indexOf(name);

				int arrgPrevIdx = (arrgIdx - 1);
				if (arrgPrevIdx < 0) {
					arrgPrevIdx = names.size() - 1;
				}
				var prevName = arrangement.get(arrgPrevIdx);
				int prevIdx = names.indexOf(prevName);

				int arrgNextIdx = (arrgIdx + 1) % names.size();
				var nextName = arrangement.get(arrgNextIdx);
				int nextIdx = names.indexOf(nextName);

				int idx = names.indexOf(name);
				int prevScore = neighborWeights[idx][prevIdx];
				int nextScore = neighborWeights[idx][nextIdx];

				score += prevScore;
				score += nextScore;
			}
			if (score > lowestScore) {
				lowestScore = score;
			}
		}
		return lowestScore;
	}

	private static List<List<String>> createArrangements(List<String> names) {
		List<List<String>> arrangements = new ArrayList<>();
		List<String> remaining = new ArrayList<>(names.subList(1, names.size()));
		generateArrangements(remaining, 0, arrangements, names.getFirst());
		return arrangements;
	}

	private static int[][] createNeighborWeights(String input, List<String> names) throws Exception {
		int[][] neighborWeights = new int[names.size()][names.size()];

		for (var line : input.lines().toList()) {
			Matcher m = PAT.matcher(line);
			if (!m.find()) {
				throw new Exception("REGEX didnt match!");
			}

			String sourceName = m.group(1);
			int mul = m.group(2).equals("gain") ? 1 : -1;
			int amount = Integer.parseInt(m.group(3));
			String targetName = m.group(4);

			neighborWeights[names.indexOf(sourceName)][names.indexOf(targetName)] = amount * mul;
		}
		return neighborWeights;
	}

	static void generateArrangements(List<String> names, int index, List<List<String>> arrangements, String firstName) {
		if (index == names.size()) {
			List<String> arrangement = new ArrayList<>();
			arrangement.add(firstName);
			arrangement.addAll(names);
			arrangements.add(arrangement);
			return;
		}

		for (int i = 0; i < names.size(); i++) {
			Collections.swap(names, index, i);

			generateArrangements(names, index + 1, arrangements, firstName);
			Collections.swap(names, index, i);
		}

	}

	static List<String> getNames(String input) {
		var lines = input.lines().toList();

		ArrayList<String> names = new ArrayList<>();
		for (String line : lines) {
			var name = line.split(" ")[0];
			if (!names.contains(name)) {
				names.add(name);
			}

		}
		return names;
	}
}
