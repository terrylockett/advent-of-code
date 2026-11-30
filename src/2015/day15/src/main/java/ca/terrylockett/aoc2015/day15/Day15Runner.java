package ca.terrylockett.aoc2015.day15;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Day15Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day15 part1: " + part1(input));
		System.out.println("2015 day15 part2: " + part2(input));
	}

	static int part1(String input) {
		List<Ingredient> ingredients = createIngredients(input);
		List<int[]> ingredientVectors = createVectors(ingredients.size(), 100);

		return getMaxScore(ingredientVectors, ingredients);
	}

	static int part2(String input) {
		List<Ingredient> ingredients = createIngredients(input);
		List<int[]> ingredientVectors = createVectors(ingredients.size(), 100);

		return getMaxScore(ingredientVectors, ingredients, 500);
	}

	private static List<Ingredient> createIngredients(String input) {
		List<Ingredient> ingredients = new ArrayList<>();

		List<String> lines = input.lines().collect(Collectors.toList());
		for (String line : lines) {
			var sp1 = line.split(": ");
			String name = sp1[0];

			var tokens = sp1[1].split(", ");
			int capacity = Integer.parseInt(tokens[0].split(" ")[1]);
			int durability = Integer.parseInt(tokens[1].split(" ")[1]);
			int flavor = Integer.parseInt(tokens[2].split(" ")[1]);
			int texture = Integer.parseInt(tokens[3].split(" ")[1]);
			int calories = Integer.parseInt(tokens[4].split(" ")[1]);
			ingredients.add(new Ingredient(name, capacity, durability, flavor, texture, calories));
		}
		return ingredients;
	}

	private static int getMaxScore(List<int[]> vecs, List<Ingredient> ingredients) {
		return getMaxScore(vecs, ingredients, 0);
	}

	/**
	 * calorieTarget of 0 ignore calorie check
	 */
	private static int getMaxScore(List<int[]> vecs, List<Ingredient> ingredients, int calorieTarget) {
		int maxScore = 0;

		for (var v : vecs) {
			int cap = 0, dur = 0, fla = 0, tex = 0, cal = 0;
			for (int i = 0; i < ingredients.size(); i++) {
				cap += ingredients.get(i).capacity * v[i];
				dur += ingredients.get(i).durability * v[i];
				fla += ingredients.get(i).flavor * v[i];
				tex += ingredients.get(i).texture * v[i];
				cal += ingredients.get(i).calories * v[i];
			}

			if (cap <= 0 || dur <= 0 || fla <= 0 || tex <= 0) {
				continue;
			}

			if (calorieTarget > 0 && cal != calorieTarget) {
				continue;
			}

			int score = cap * dur * fla * tex;
			if (score > maxScore) {
				maxScore = score;
			}
		}
		return maxScore;
	}

	public static List<int[]> createVectors(int types, int length) {
		List<int[]> out = new ArrayList<>();
		fill(0, length, new int[types], out, types);
		return out;
	}

	private static void fill(int idx, int remaining, int[] counts, List<int[]> out, int types) {
		if (idx == types - 1) {
			counts[idx] = remaining;
			out.add(counts.clone());
			return;
		}
		for (int c = remaining; c >= 0; c--) {
			counts[idx] = c;
			fill(idx + 1, remaining - c, counts, out, types);
		}
	}
	void blah(List<Ingredient> ingredients) {

	}

}
