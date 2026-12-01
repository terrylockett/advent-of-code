package ca.terrylockett.aoc2015.day17;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class Day17Runner {

	static final String INPUT_FILE_NAME = "input.txt";
	private static final int TARGET = 150;

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day17 part1: " + part1(input, TARGET));
		System.out.println("2015 day17 part2: " + part2(input, TARGET));
	}

	static int part1(String input, int target) {
		List<List<Integer>> results = getContainerCombos(input, target);
		return results.size();
	}

	static int part2(String input, int target) {
		List<List<Integer>> results = getContainerCombos(input, target);

		int minSize = results.stream()
				.mapToInt(List::size)
				.min()
				.orElse(Integer.MAX_VALUE);

		return results.stream()
				.filter(i-> i.size()==minSize)
				.toList()
				.size();
	}

	@NotNull
	private static List<List<Integer>> getContainerCombos(String input, int target) {
		List<Integer> containers = 	input.lines()
				.map(Integer::parseInt)
				.sorted()
				.toList();

		List<List<Integer>> results = new ArrayList<>();

		dfs(containers, target, 0, new ArrayList<>(), results);
		return results;
	}

	private static void dfs(List<Integer> containers, int remaining, int startIdx, List<Integer> currentCombo, List<List<Integer>> results) {
		if (remaining == 0) {
			results.add(new ArrayList<>(currentCombo));
			return;
		}

		for (int i=startIdx; i< containers.size(); i++){
			if (containers.get(i) > remaining) {
				break;
			}

			currentCombo.add(containers.get(i));
			dfs(containers, remaining-containers.get(i), i+1, currentCombo, results);
			currentCombo.removeLast();
		}
	}

}
