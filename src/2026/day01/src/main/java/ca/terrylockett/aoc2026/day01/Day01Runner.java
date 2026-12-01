package ca.terrylockett.aoc2026.day01;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day01 part1: " + part1(input));
		System.out.println("2026 day01 part2: " + part2(input));
	}

	static int part1(String input) {
		List<Integer> sortedIds = createSortedIdsList(input, Comparator.reverseOrder());
		return productOfFirstNIds(sortedIds, 3);
	}

	static int part2(String input) {
		List<Integer> sortedIds = createSortedIdsList(input, Comparator.naturalOrder());
		return productOfFirstNIds(sortedIds, 3);
	}

	@NotNull
	private static List<Integer> createSortedIdsList(String input, Comparator<Integer> comparator) {
		Map<Integer, Integer> idCounts = new HashMap<>();

		for (String line : input.lines().toList()) {
			int id = Integer.parseInt(line);
			int newValue = idCounts.getOrDefault(id, 0) + 1;
			idCounts.put(id, newValue);
		}

		return idCounts.entrySet().stream()
				.sorted(Map.Entry.comparingByValue(comparator))
				.map(Map.Entry::getKey)
				.toList();
	}

	/**
	 * return the product of the first n ids.
	 *
	 * @param sortedIds sorted list of Ids
	 * @param count number of ids to multiply
	 * @return product of the first n ids
	 */
	private static int productOfFirstNIds(List<Integer> sortedIds, int count) {
		if (sortedIds.size() < count) {
			throw new RuntimeException("Not enough Ids to calculate result");
		}
		int total = 1;
		for (int i = 0; i < count; i++) {
			total *= sortedIds.get(i);
		}
		return total;
	}

}
