package ca.terrylockett.aoc2015.day09;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day09Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	private static final Pattern PAT = Pattern.compile("(\\w+) to (\\w+) = (\\d+)");

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day09 part1: " + part1(input));
		System.out.println("2015 day09 part2: " + part2(input));
	}

	static int part1(String input) {
		int[][] distanceMatrix = parseInput(input);

		int citiesCount = distanceMatrix.length;
		int[][] distanceCache = new int[1 << citiesCount][citiesCount];

		for (int[] row : distanceCache) {
			Arrays.fill(row, -1);
		}

        return shortestDistance(1, 0, distanceMatrix, distanceCache);
	}

	static int part2(String input) {
		int[][] distanceMatrix = parseInput(input);

		int citiesCount = distanceMatrix.length;
		int[][] distanceCache = new int[1 << citiesCount][citiesCount];

		for (int[] row : distanceCache) {
			Arrays.fill(row, -1);
		}

		// var answer = longestDistance(1, 0, distanceMatrix, distanceCache);
		int answer = Integer.MIN_VALUE;

		for (int city = 0; city < citiesCount; city++) {
			int result = longestDistance(1 << city, city, distanceMatrix, distanceCache);

			answer = Math.max(answer, result);
		}

		return answer;

	}

	public static int shortestDistance(int mask, int pos, int[][] DistanceMatrix, int[][] distanceCache) {
		int citiesCount = DistanceMatrix.length;

		if (mask == (1 << citiesCount) - 1) {
			return 0;
		}

		if (distanceCache[mask][pos] != -1) {
			return distanceCache[mask][pos];
		}

		int answer = Integer.MAX_VALUE;

		for (int city = 0; city < citiesCount; city++) {

			if ((mask & (1 << city)) == 0) {
				int newMask = mask | (1 << city);
				int cost = DistanceMatrix[pos][city] + shortestDistance(newMask, city, DistanceMatrix, distanceCache);
				answer = Math.min(answer, cost);
			}
		}

		distanceCache[mask][pos] = answer;
		return answer;
	}

	public static int longestDistance(int mask, int pos, int[][] DistanceMatrix, int[][] distanceCache) {
		int citiesCount = DistanceMatrix.length;

		if (mask == (1 << citiesCount) - 1) {
			return 0;
		}

		if (distanceCache[mask][pos] != -1) {
			return distanceCache[mask][pos];
		}

		int answer = -100;

		for (int city = 0; city < citiesCount; city++) {

			if ((mask & (1 << city)) == 0) {
				int newMask = mask | (1 << city);
				int cost = DistanceMatrix[pos][city] + longestDistance(newMask, city, DistanceMatrix, distanceCache);
				answer = Math.max(answer, cost);
			}
		}

		distanceCache[mask][pos] = answer;
		return answer;
	}

	static Map<String, Integer> parseCitiesMap(String input) {
		List<String> lines = input.lines().toList();

		final Map<String, Integer> citiesMap = new HashMap<>();

		for (String line : lines) {
			Matcher m = PAT.matcher(line);
			m.find();

			String c1 = m.group(1);
			String c2 = m.group(2);

			if (!citiesMap.containsKey(c1)) {
				citiesMap.put(c1, citiesMap.size());
			}
			if (!citiesMap.containsKey(c2)) {
				citiesMap.put(c2, citiesMap.size());
			}
		}

		return citiesMap;
	}

	static int[][] parseInput(String input) {
		Map<String, Integer> citiesMap = parseCitiesMap(input);
		List<String> lines = input.lines().toList();

		for (String line : lines) {
			Matcher m = PAT.matcher(line);
			m.find();

			String c1 = m.group(1);
			String c2 = m.group(2);

			if (!citiesMap.containsKey(c1)) {
				citiesMap.put(c1, citiesMap.size());
			}
			if (!citiesMap.containsKey(c2)) {
				citiesMap.put(c2, citiesMap.size());
			}
		}

		int citiesCount = citiesMap.size();
		int[][] distanceMatrix = new int[citiesCount][citiesCount];
		for (int i = 0; i < distanceMatrix.length; i++) {
			distanceMatrix[i][i] = 0;
		}
		for (String line : lines) {
			Matcher m = PAT.matcher(line);
			m.find();
			String sourceCity = m.group(1);
			String targetCity = m.group(2);
			int distance = Integer.parseInt(m.group(3));

			int sourceIndex = citiesMap.get(sourceCity);
			int targetIndex = citiesMap.get(targetCity);
			distanceMatrix[sourceIndex][targetIndex] = distance;
			distanceMatrix[targetIndex][sourceIndex] = distance;
		}


		return distanceMatrix;
	}
}
