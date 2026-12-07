package ca.terrylockett.aoc2026.day06;

import ca.terrylockett.aoccommon.input.PuzzleInput;

import java.util.*;

public class Day06Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day06 part1: " + part1(input));
		System.out.println("2026 day06 part2: " + part2(input));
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

	static String part2(String input) {
		Map<Integer, Set<Integer>> nodes = parseInput(input);
		List<Integer> edgeRingNodeIds = getEdgeNodeIds(nodes);

		List<List<Integer>> edgeSets = getEdgeSets(nodes, edgeRingNodeIds);
		assert edgeSets.size() == 4;
		int gridSize = edgeSets.getFirst().size();


		int[][] grid = new int[0][];
		for (var currentEdgeSet : edgeSets) {
			grid = createGridFromEdgeRow(nodes, currentEdgeSet);

			//find nodes one and two
			int node1x = 0; int node1y = 0;
			int node2x = 0; int node2y = 0;
			for (int x = 0; x < gridSize; x++) {
				for (int y = 0; y < gridSize; y++) {
					switch (grid[x][y]) {
						case 1 -> {
							node1x = x;
							node1y = y;
						}
						case 2 -> {
							node2x = x;
							node2y = y;
						}
						default -> {
						}
					}
				}
			}
			/*
			check if nodes one and two are in correct spot.
			- The light with ID 1 goes at coordinates 47,30.
			- The light with ID 2 goes at coordinates 29,59.
			therefor:
			- x diff = 18
			- y diff = -29
			 */
			if (node1x - node2x != 18) {
				continue;
			}
			if (node1y - node2y != -29) {
				continue;
			}
			break;
		}

		assert grid.length >1;
		//found valid grid
		// calc node 2026 value based on node 1's offest

		int offsetX=0;
		int offsetY=0;
		int targetX=0;
		int targetY=0;
		for (int x=0; x<grid.length; x++) {
			for (int y=0; y<grid.length; y++){
				if (grid[x][y] == 1) {
					//1 is at 47,30
					offsetX = 47-x;
					offsetY = 30-y;
				}else if (grid[x][y] == 2026) {
					targetX=x;
					targetY=y;
				}
			}
		}

		return (targetX+offsetX)+"," +(targetY+offsetY);
	}

	private static int[][] createGridFromEdgeRow(Map<Integer, Set<Integer>> nodes, List<Integer> topRowEdgeNodes ) {

		int gridSize = topRowEdgeNodes.size();
		int[][] grid = new int[gridSize][gridSize];
		List<Integer> visited = new ArrayList<>();
		visited.addAll(topRowEdgeNodes);

		//build the grid
		for (int x=0; x < gridSize; x ++) {
			grid[x][0] = topRowEdgeNodes.get(x);
			List<Integer> nextRow = new ArrayList<>();
			for (int y=0; y< topRowEdgeNodes.size(); y++) {
				grid[x][y] = topRowEdgeNodes.get(y);
				for (var l : nodes.get(topRowEdgeNodes.get(y))) {
					if (!visited.contains(l)) {
						nextRow.add(l);
					}
					visited.add(l);
				}
			}
			topRowEdgeNodes = nextRow;
		}

		return grid;

	}

	private static List<List<Integer>> getEdgeSets(Map<Integer, Set<Integer>> nodes, List<Integer> edgeRingNodeIds) {
		List<List<Integer>> edgeSets = new ArrayList<>();

		List<Integer> cornerIds = edgeRingNodeIds.stream().filter(id-> nodes.get(id).size() == 2).toList();
		assert cornerIds.size() == 4;


		int corner1 = cornerIds.getFirst();
		List<Integer> edge1Ids = new ArrayList<>();
		edge1Ids.add(corner1);
		List<Integer> edge2Ids = new ArrayList<>();
		edge2Ids.add(corner1);

		List<Integer> startingCornerLinks = nodes.get(corner1).stream().toList();
		getEdge(startingCornerLinks.get(0), edge1Ids, nodes, edgeRingNodeIds);
		getEdge(startingCornerLinks.get(1), edge2Ids, nodes, edgeRingNodeIds);

		edgeSets.add(edge1Ids);
		edgeSets.add(edge2Ids);


		//get other corner and repeat
		int corner4 = 0;
		for (var id : cornerIds ) {
			if (!edge1Ids.contains(id) && !edge2Ids.contains(id)) {
				corner4 = id;
				break;
			}
		}

		List<Integer> edge3Ids = new ArrayList<>();
		edge3Ids.add(corner4);
		List<Integer> edge4Ids = new ArrayList<>();
		edge4Ids.add(corner4);

		startingCornerLinks = nodes.get(corner4).stream().toList();
		getEdge(startingCornerLinks.get(0), edge3Ids, nodes, edgeRingNodeIds);
		getEdge(startingCornerLinks.get(1), edge4Ids, nodes, edgeRingNodeIds);

		edgeSets.add(edge3Ids);
		edgeSets.add(edge4Ids);

		return edgeSets;
	}

	private static void getEdge(int startNodeId, List<Integer> resultEdgeIds, Map<Integer, Set<Integer>> nodes, List<Integer> edgeRingNodeIds) {
		int currentTest = startNodeId;
		while (true) {

			resultEdgeIds.add(currentTest);
			if (nodes.get(currentTest).size() == 2) {
				//hit the next corner
				break;
			}

			for (var n : nodes.get(currentTest)) {
				if (edgeRingNodeIds.contains(n)) {
					if (!resultEdgeIds.contains(n)) {
						currentTest = n;
						break;
					}
				}
			}
		}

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
