package ca.terrylockett.aoc2026.day02;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Day02Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day02 part1: " + part1(input));
		System.out.println("2026 day02 part2: " + part2(input));
	}

	enum Colour {
		RED,
		ORANGE,
		YELLOW,
		GREEN,
		BLUE,
		VIOLET;

		static public Colour fromChar(char c) {
			return switch (c) {
				case 'r' -> Colour.RED;
				case 'o' -> Colour.ORANGE;
				case 'y' -> Colour.YELLOW;
				case 'g' -> Colour.GREEN;
				case 'b' -> Colour.BLUE;
				case 'v' -> Colour.VIOLET;
				default -> throw new IllegalStateException("Unexpected value: " + c);
			};
		}

		public int travelDistance(Colour cin) {
			int c1 = this.ordinal();
			int c2 = cin.ordinal();
			if (c1 == c2) {
				return 6;
			} else if (c2 > c1) {
				return c2-c1;
			} else {
				return (6-c1)+c2;
			}
		}

		public int compare(Colour colour) {
			int c1 = this.ordinal();
			int c2 = colour.ordinal();
			return Integer.compare(c2, c1);
		}
	}

	static int part1(String input) {
		List<Character> tokens = tokenizeInput(input);
		return travel(tokens);
	}

	static int part2(String input) {
		List<Character> tokens = tokenizeInput(input);
		sortTokens(tokens);
		return travel(tokens);
	}

	private static int travel(List<Character> tokens) {
		Colour currentColour = Colour.RED;
		int totalDistance = 0;
		for (char token : tokens){
			Colour nextColor = Colour.fromChar(token);
			totalDistance += currentColour.travelDistance(nextColor);
			currentColour = nextColor;
		}

		return totalDistance;
	}

	static void sortTokens(List<Character> tokens) {
		tokens.sort((o1, o2) -> Colour.fromChar(o1).compare(Colour.fromChar(o2)));
		tokens.sort(Comparator.comparing(c -> c != 'r'));
	}

	private static List<Character> tokenizeInput(String input) {
		return  input.lines()
				.findFirst()
				.orElseThrow()
				.chars().
				mapToObj(c -> (char) c)
				.collect(Collectors.toList());
	}
}
