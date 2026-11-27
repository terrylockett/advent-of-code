package ca.terrylockett.aoc2021.day04;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Day04Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2021 day04 part1: " + part01(input));
		System.out.println("2021 day04 part2: " + part02(input));
	}

	static Integer part01(String input) throws Exception {
		List<Integer> drawNumbers = getDrawNumbers(input);
		List<BingoCard> cards = parseBingCards(input);

		for (Integer numberPlayed : drawNumbers) {
			for (BingoCard card : cards) {
				Optional<Integer> result = card.playNumber(numberPlayed);
				if (result.isPresent()) {
					return result.get();
				}
			}
		}
		throw new Exception("Didnt find value!!! omg panic");
	}

	static Integer part02(String input) throws Exception {
		List<Integer> drawNumbers = getDrawNumbers(input);
		List<BingoCard> cards = parseBingCards(input);

		for (Integer numberPlayed : drawNumbers) {
			int winnerScore = 0;
			for (BingoCard card : cards) {
				if (card.isComplete()) {
					continue;
				}
				Optional<Integer> result = card.playNumber(numberPlayed);
				if (result.isPresent()) {
					winnerScore = result.get();
				}
			}
			if (winnerScore != 0) {
				if (cards.stream().allMatch(BingoCard::isComplete)) {
					return winnerScore;
				}
			}
		}
		throw new Exception("Didnt find value!!! omg panic");
	}

	static List<Integer> getDrawNumbers(String input) {
		String topLine = input.lines().findFirst().orElseThrow();
		return Arrays.stream(topLine.split(",")).map(String::trim) // Remove extra spaces
				.map(Integer::valueOf) // Convert to Integer object
				.toList();
	}

	static List<BingoCard> parseBingCards(String input) {
		List<BingoCard> bingoCards = new ArrayList<>();
		List<String> lines = input.lines().toList();

		var builder = new BingoCard.BingoCardBuilder();
		for (int i = 2; i < lines.size(); i++) {
			String line = lines.get(i).trim();
			if (line.isEmpty()) {
				bingoCards.add(builder.Build());
				builder = new BingoCard.BingoCardBuilder();
				continue;
			}

			var tokens = line.split("\\s+");
			assert tokens.length == 5;
			var row = Arrays.stream(tokens).map(Integer::parseInt).toArray(Integer[]::new);
			builder.addRow(row);
		}
		bingoCards.add(builder.Build());// final one

		return bingoCards;
	}
}
