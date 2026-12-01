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

	static final Map<String, Integer> ACTUAL_ATTR = new HashMap<>();
	static {
		ACTUAL_ATTR.put("children", 3);
		ACTUAL_ATTR.put("cats", 7);
		ACTUAL_ATTR.put("samoyeds", 2);
		ACTUAL_ATTR.put("pomeranians", 3);
		ACTUAL_ATTR.put("akitas", 0);
		ACTUAL_ATTR.put("vizslas", 0);
		ACTUAL_ATTR.put("goldfish", 5);
		ACTUAL_ATTR.put("trees", 3);
		ACTUAL_ATTR.put("cars", 2);
		ACTUAL_ATTR.put("perfumes", 1);
	}

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day16 part1: " + part1(input));
		// System.out.println("2015 day16 part2: " + part2(input));
	}

	static int part1(String input) {
		Map<Integer, Map<String, Integer>> map = createSueAttrMaps(input);

		for (var actualEntry : ACTUAL_ATTR.entrySet()) {
			var actualAttrName = actualEntry.getKey();
			var actualAttrValue = actualEntry.getValue();

			Set<Integer> suesToRemove = new HashSet<>();
			for (var sueEntry : map.entrySet()) {
				var sueMap = sueEntry.getValue();
				if (sueMap.containsKey(actualAttrName)) {
					if (!sueMap.get(actualAttrName).equals(actualAttrValue)) {
						suesToRemove.add(sueEntry.getKey());
					}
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
