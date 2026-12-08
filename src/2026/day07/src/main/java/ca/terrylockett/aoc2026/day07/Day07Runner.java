package ca.terrylockett.aoc2026.day07;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.*;
import java.util.stream.Collectors;

public class Day07Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day07 part1: " + part1(input));
		 System.out.println("2026 day07 part2: " + part2(input));
	}

	static String part1(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());
		List<String> directInstructions = new ArrayList<>();
		List<String> dependentInstructions = new ArrayList<>();
		parseInstruction(lines, directInstructions, dependentInstructions);

		Map<String, Vector2> coordsMap = new HashMap<>();
		processDirectInstructions(directInstructions, coordsMap);

		// process dependent instructions until we find SHOVEL
		while (!directInstructions.isEmpty()) {
			if (coordsMap.containsKey("SHOVEL")) {
				// found it.
				break;
			}
			processDependentInstructions(dependentInstructions, coordsMap);
		}

		return coordsMap.get("SHOVEL").toString();
	}

	static String part2(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());
		List<String> directInstructions = new ArrayList<>();
		List<String> dependentInstructions = new ArrayList<>();
		parseInstruction(lines, directInstructions, dependentInstructions);

		Map<String, Vector2> coordsMap = new HashMap<>();
		processDirectInstructions(directInstructions, coordsMap);
		
		var targetInsList = dependentInstructions.stream().filter(i -> i.contains("X")).collect(Collectors.toList());
		assert targetInsList.size() == 1;
		
		var targetIns = targetInsList.get(0);
		System.out.println("targetIns = " + targetIns);

	
		return "TODO";
	}

	static void processDirectInstructions(List<String> directInstructions, Map<String, Vector2> coords) {
		for (String instruction : directInstructions) {
			var tokens1 = instruction.split(" is at ");
			var key = tokens1[0];
			var coordTokens = tokens1[1].split(",");
			int x = Integer.parseInt(coordTokens[0]);
			int y = Integer.parseInt(coordTokens[1]);
			if (coords.containsKey(key) && !Objects.equals(coords.get(key).toString(), new Vector2(x, y).toString())) {
				System.out.println("direct collision");
			}
			coords.put(key, new Vector2(x, y));
		}
	}

	static void processDependentInstructions(List<String> dependentInstructions, Map<String, Vector2> coordsMap) {
		var itr = dependentInstructions.listIterator();
		while (itr.hasNext()) {
			String instruction = itr.next();
			if (instruction.contains("is between")) {
				// D is between E and B
				var tokens = instruction.split(" ");
				String target = tokens[0];
				String source1 = tokens[3];
				String source2 = tokens[5];
				if (coordsMap.containsKey(source1) && coordsMap.containsKey(source2)) {
					//t = (s1.x + s2.x)/2
					Vector2 v1 = coordsMap.get(source1);
					Vector2 v2 = coordsMap.get(source2);

					Vector2 middleVector = new Vector2((v1.x + v2.x) / 2, (v1.y + v2.y) / 2);
					if (coordsMap.containsKey(target) && !coordsMap.get(target).equals(middleVector)) {
						System.out.println("collison: " + target);
					}
					coordsMap.put(target, middleVector);
					
					// remove processed instruction
					itr.remove();
				}
				else if (coordsMap.containsKey(target) && coordsMap.containsKey(source2)) {
					// solve for s1
					//t.x = (s1.x + s2.x)/2
					//2t.x = (s1.x + s2.x)
					//(2t) - s2.x = s1.x
					Vector2 s2 = coordsMap.get(source2);
					Vector2 t= coordsMap.get(target);
					Vector2 s1 = new Vector2((2*t.x)-s2.x, (2*t.y)-s2.y);
					if (coordsMap.containsKey(target)&& !coordsMap.get(target).equals(s1)) {
						System.out.println("collison: " + target);
					}
					coordsMap.put(source1, s1);
					itr.remove();
				} else if (coordsMap.containsKey(target) && coordsMap.containsKey(source1)) {

					//solve for s2
					//t.x= (s1.x + s2.x)/2
					//2t.x=(s1.x + s2.x)
					//(2t.x)-s1.x = s2.x
					Vector2 s1 = coordsMap.get(source1);
					Vector2 t= coordsMap.get(target);
					Vector2 s2 = new Vector2((2*t.x)-s1.x, (2*t.y)-s1.y);
					if (coordsMap.containsKey(target)&& !coordsMap.get(target).equals(s2)) {
						System.out.println("collison: " + target);
					}
					coordsMap.put(source2, s2);
					itr.remove();
				}

			} else {
				// G is +0,-0 from H
				var tokens = instruction.split(" ");
				String target = tokens[0];
				String source = tokens[4];
				if (coordsMap.containsKey(source)) {
					String offset = tokens[2];
					var offsetTokens = offset.split(",");
					int xOff = Integer.parseInt(offsetTokens[0]);
					int yOff = Integer.parseInt(offsetTokens[1]);
					Vector2 sourceVec = coordsMap.get(source);
					Vector2 newVec =  new Vector2(xOff + sourceVec.x, yOff + sourceVec.y);
					if (coordsMap.containsKey(target)&& !coordsMap.get(target).equals(newVec)) {
						System.out.println("collison: " + target);
					}
					coordsMap.put(target, newVec);
					
					// remove processes instruction
					itr.remove();
				} else  if (coordsMap.containsKey(target)) {
					String offset = tokens[2];
					var offsetTokens = offset.split(",");
					int xOff =-1* Integer.parseInt(offsetTokens[0]);
					int yOff =-1* Integer.parseInt(offsetTokens[1]);
					Vector2 targetVec = coordsMap.get(target);
					Vector2 newVec = new Vector2(xOff + targetVec.x, yOff + targetVec.y);

					if (coordsMap.containsKey(target)&& !coordsMap.get(target).equals(newVec)) {
						System.out.println("collison: " + target);
					}
					coordsMap.put(source, newVec);
					itr.remove();
				}
			}
		}
	}

	private static void parseInstruction(List<String> lines, List<String> directInstructions,
			List<String> dependentInstructions) {
		for (String line : lines) {
			if (line.contains("is at")) {
				directInstructions.add(line);
			} else {
				dependentInstructions.add(line);
			}
		}
	}

	static class Vector2 {
		final int x;
		final int y;

		public Vector2(int x, int y) {
			this.x = x;
			this.y = y;
		}

		@Override
		public String toString() {
			return x + "," + y;
		}
	}
}
