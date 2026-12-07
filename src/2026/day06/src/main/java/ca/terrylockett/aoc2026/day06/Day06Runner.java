package ca.terrylockett.aoc2026.day06;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.*;

public class Day06Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day06 part1: " + part1(input));
		//System.out.println("2026 day06 part2: " + part2(input));
	}


	static int part1(String input) {
		Map<Integer, Set<Integer>> nodes = parseInput(input);
		List<Integer> edgeNodeIds = getEdgeNodeIds(nodes);

		Set<Integer> innerRingNodes;
		do {
			innerRingNodes = new HashSet<>();
			for (var edgeNode : edgeNodeIds) {
				Set<Integer> links = nodes.get(edgeNode);
				for (var targetId : links) {
					if (!edgeNodeIds.contains(targetId)) {
						innerRingNodes.add(targetId);
					}
				}

			}
			edgeNodeIds.addAll(innerRingNodes);
		} while (innerRingNodes.size() > 1);

		return innerRingNodes.stream().findFirst().orElse(-100);
	}




	static Map<Integer, Set<Integer>> parseInput(String input) {
		List<String> lines = input.lines().toList();

		Map<Integer, Set<Integer>> newNodes = new HashMap<>();

		for (String line : lines) {
			var tokens = line.split("-");
			int id = Integer.parseInt(tokens[0]);
			List<Integer> links = Arrays.stream(tokens[1].split(",")).map(Integer::parseInt).toList();

			if (!newNodes.containsKey(id)) {
				newNodes.put(id, new HashSet<>());
			}
			for (int linkId : links) {
				newNodes.get(id).add(linkId);
				// reverse links too
				if (!newNodes.containsKey(linkId)) {
					newNodes.put(linkId, new HashSet<>());
				}
				newNodes.get(linkId).add(id);
			}

		}


		return newNodes;
	}


	private static List<Integer> getEdgeNodeIds(Map<Integer, Set<Integer>> nodesMap) {
		var corners = new ArrayList<Integer>();
		for (var entry : nodesMap.entrySet()) {
			if (entry.getValue().size() < 4) {
				corners.add(entry.getKey());
			}
		}
		return corners;
	}

}
