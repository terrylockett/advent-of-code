package ca.terrylockett.aoc2026.day02;

import ca.terrylockett.aoccommon.input.PuzzleInput;

public class Day02Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day02 part1: " + part1(input));
		//System.out.println("2026 day02 part2: " + part2(input));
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
	}

	static int part1(String input) {
		char[] tokens = input.lines().findFirst().orElseThrow().toCharArray();

		Colour currentColour = Colour.RED;
		int totalDistance = 0;
		for (char token : tokens){
			Colour nextColor = Colour.fromChar(token);
			totalDistance += currentColour.travelDistance(nextColor);
			currentColour = nextColor;
		}

		return totalDistance;
	}

}
