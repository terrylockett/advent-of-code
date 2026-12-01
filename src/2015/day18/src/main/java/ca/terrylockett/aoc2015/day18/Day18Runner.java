package ca.terrylockett.aoc2015.day18;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import ca.terrylockett.aoccommon.structures.Grid;
import ca.terrylockett.aoccommon.structures.Range;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;

public class Day18Runner {

	static final String INPUT_FILE_NAME = "input.txt";
	public static final int ITERATIONS = 100;

	public static void main(String[] args) {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day18 part1: " + part1(input, ITERATIONS));
		System.out.println("2015 day18 part2: " + part2(input, ITERATIONS));
	}

	static int part1(String input, int iterations) {
		Grid grid = createGrid(input);

		for (int i = 0; i < iterations; i++) {
			Grid clone = new Grid(grid);
			var itr = grid.cellIterator();
			while (itr.hasNext()) {
				var cell = itr.next();
				int enabled = enabledNeighborCount(grid, cell);
				if (cell.value == '.') {
					// Off --> A light which is off turns on if exactly 3 neighbors are on, and
					// stays off otherwise.
					if (enabled == 3) {
						clone.setCell(cell.row, cell.col, '#');
					}
				} else {
					// On --> A light which is on stays on when 2 or 3 neighbors are on, and turns
					// off otherwise.
					if (!new Range(2, 3).containsInclusive(enabled)) {
						clone.setCell(cell.row, cell.col, '.');
					}
				}
			}
			grid = clone;
		}

		return enabledLights(grid);
	}

	static int part2(String input, int iterations) {
		Grid grid = createGrid(input);
		grid.setCell(0, 0, '#');
		grid.setCell(0, grid.getColCount()-1, '#');
		grid.setCell(grid.getRowCount()-1, grid.getColCount()-1, '#');
		grid.setCell(grid.getRowCount()-1, 0, '#');
		

		for (int i = 0; i < iterations; i++) {
			Grid clone = new Grid(grid);
			var itr = grid.cellIterator();
			while (itr.hasNext()) {
				var cell = itr.next();
				if (isCornerCell(grid, cell)) {
					continue;
				}
				int enabled = enabledNeighborCount(grid, cell);
				if (cell.value == '.') {
					if (enabled == 3) {
						clone.setCell(cell.row, cell.col, '#');
					}
				} else {
					if (!new Range(2, 3).containsInclusive(enabled)) {
						clone.setCell(cell.row, cell.col, '.');
					}
				}
			}
			grid = clone;
		}

		return enabledLights(grid);
	}

	static boolean isCornerCell(Grid grid, Grid.Cell cell) {
		if (cell.row == 0 && cell.col == 0) {
			return true;
		}
		if (cell.row == grid.getRowCount()-1 && cell.col == grid.getColCount()-1) {
			return true;
		}
		if (cell.row == 0 && cell.col == grid.getColCount()-1) {
			return true;
		}
		if (cell.row == grid.getRowCount()-1 && cell.col == 0) {
			return true;
		}
		return false;
	}
	
	@NotNull
	private static Grid createGrid(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());
		int width = lines.get(0).length();
		int height = lines.size();

		Grid grid = new Grid(width, height, '.');

		for (int row = 0; row < height; row++) {
			for (int col = 0; col < width; col++) {
				char c = lines.get(row).charAt(col);
				grid.setCell(row, col, c);
			}
		}
		return grid;
	}

	static int enabledNeighborCount(Grid grid, Grid.Cell cell) {
		int enabled = 0;
		for (Grid.Direction dir : Grid.Direction.values()) {
			char neighbor = grid.peekNeighbour(cell.row, cell.col, dir).orElse('.');

			if (neighbor == '#') {
				enabled++;
			}
		}
		return enabled;
	}

	static int enabledLights(Grid grid) {
		int enabled = 0;
		var itr = grid.cellIterator();
		while (itr.hasNext()) {
			var cell = itr.next();
			if (cell.value == '#') {
				enabled++;
			}
		}
		return enabled;
	}
}
