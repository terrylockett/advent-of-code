package ca.terrylockett.aoc2015.day16;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day16Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	static final Pattern SUE_INDEX_PAT = Pattern.compile("Sue (\\d+): ");
	static final Pattern ATT_PARSE_PAT = Pattern.compile("(\\w+): (\\d+)(:?,\\s|$)");

	enum Direction {
		Grater, Less, Equal
    }

	enum TICKER_TAPE {
		CHILDREN("children", 3, Direction.Equal),
		CATS("cats", 7, Direction.Grater),
		SAMOYEDS("samoyeds", 2, Direction.Equal),
		POMERANIANS("pomeranians", 3, Direction.Less),
		AKITAS("akitas", 0, Direction.Equal),
		VIZSLAS("vizslas", 0, Direction.Equal),
		GOLDFISH("goldfish", 5, Direction.Less),
		TREES("trees", 3, Direction.Grater),
		CARS("cars", 2, Direction.Equal),
		PERFUMES("perfumes", 1, Direction.Equal)
		;

		final String name;
		final int value;
		final Direction dir;

		TICKER_TAPE(String name, int value, Direction dir) {
			this.name = name;
			this.value = value;
			this.dir = dir;
		}
	}

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day16 part1: " + part1(input));
		System.out.println("2015 day16 part2: " + part2(input));
	}

	static int part1(String input) {
		Map<Integer, Map<String, Integer>> map = createSueAttrMaps(input);

		for (var ticker : TICKER_TAPE.values()) {
			Set<Integer> suesToRemove = new HashSet<>();
			for (var sueEntry : map.entrySet()) {
				if (!sueEntry.getValue().containsKey(ticker.name)) {
					continue;
				}

				if (!sueEntry.getValue().get(ticker.name).equals(ticker.value)) {
					suesToRemove.add(sueEntry.getKey());
				}
			}

			for (int idx : suesToRemove) {
				map.remove(idx);
			}
		}

		return map.entrySet().iterator().next().getKey();
	}

	static int part2(String input) {
		Map<Integer, Map<String, Integer>> map = createSueAttrMaps(input);

		for (TICKER_TAPE ticker : TICKER_TAPE.values()) {
			Set<Integer> suesToRemove = new HashSet<>();
			for (var sueEntry : map.entrySet()) {
				if (!sueEntry.getValue().containsKey(ticker.name)) {
					continue;
				}

				var sueMap = sueEntry.getValue();
				boolean isInvalidSue = switch (ticker.dir) {
					case Grater -> !(sueMap.get(ticker.name) > ticker.value);
					case Less -> !(sueMap.get(ticker.name) < ticker.value);
					case Equal -> !sueMap.get(ticker.name).equals(ticker.value);
				};
				if (isInvalidSue) {
					suesToRemove.add(sueEntry.getKey());
				}

			}
			for (int idx : suesToRemove) {
				map.remove(idx);
			}
		}

		return map.entrySet().iterator().next().getKey();
	}

	@NotNull
	private static Map<Integer, Map<String, Integer>> createSueAttrMaps(String input) {
		Map<Integer, Map<String, Integer>> map = new HashMap<>();

		List<String> lines = input.lines().toList();
		for (String line : lines) {
			Matcher m = SUE_INDEX_PAT.matcher(line);
			if (!m.find()) {
				throw new RuntimeException("Sue index pattern did not match");
			}

			int sueIndex = Integer.parseInt(m.group(1));

			var attributesString = line.substring(m.end());
			m = ATT_PARSE_PAT.matcher(attributesString);

			Map<String, Integer> attributes = new HashMap<>();
			while (m.find()) {
				String name = m.group(1);
				int value = Integer.parseInt(m.group(2));
				attributes.put(name, value);
			}

			map.put(sueIndex, attributes);
		}
		return map;
	}
}
