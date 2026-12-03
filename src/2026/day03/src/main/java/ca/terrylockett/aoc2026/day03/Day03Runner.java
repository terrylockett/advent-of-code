package ca.terrylockett.aoc2026.day03;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import ca.terrylockett.aoccommon.structures.Grid;

import java.util.List;
import java.util.stream.Collectors;

public class Day03Runner {

	static final String INPUT_FILE_NAME = "input.txt";

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2026 day03 part1: " + part1(input));
		System.out.println("2026 day03 part2: " + part2(input));
	}

	static int part1(String input) {
		Grid grid = makeGrid(input);

		int count = 0;
		var itr = grid.cellIterator();
		while (itr.hasNext()) {
			var cell = itr.next();
			if (grid.peekNeighbour(cell.row, cell.col, Grid.Direction.E).isEmpty()) {
				continue; // right edge
			}
			if (grid.peekNeighbour(cell.row, cell.col, Grid.Direction.S).isEmpty()) {
				continue; // bottom edge
			}
			count += countSquaresForCell(grid, cell);
		}

		return count;
	}

	/**
	 * part 1
	 */
	static int countSquaresForCell(Grid grid, Grid.Cell cell) {
		int sourceRow = cell.row;
		int sourceCol = cell.col;
		if ('#' != grid.getCell(sourceRow, sourceCol)) {
			return 0;
		}

		int count = 0;
		for (int targetCol = sourceCol + 1; targetCol < grid.getColCount(); targetCol++) {
			if ('#' != grid.getCell(sourceRow, targetCol)) {
				continue;
			}

			// found horizontal pair.
			// now check if the target row also has '#' in both columns
			int distance = targetCol - sourceCol;
			int targetRow = sourceRow + distance;
			if (targetRow >= grid.getRowCount()) {
				continue;
			}
			if ('#' == grid.getCell(targetRow, sourceCol)) {
				if ('#' == grid.getCell(targetRow, targetCol)) {
					count++;
				}
			}
		}
		
		return count;
	}

	static int part2(String input) {
		Grid grid = makeGrid(input);

		int count = 0;
		var itr = grid.cellIterator();
		while (itr.hasNext()) {
			var cell = itr.next();
			count += countSquareWRotation(grid, cell);
		}

		return count;
	}

	/**
	 * part 2
	 */
	static int countSquareWRotation(Grid grid, Grid.Cell cell) {
		int sourceRow = cell.row;
		int sourceCol = cell.col;
		if ('#' != grid.getCell(sourceRow, sourceCol)) {
			return 0;
		}

		int count = 0;

		// check all cells where col > source.col and row >= source.row
		for (int targetCol = sourceCol + 1; targetCol < grid.getColCount(); targetCol++) {
			for (int targetRow = sourceRow; targetRow < grid.getRowCount(); targetRow++) {
				if ('#' != grid.peek(targetRow, targetCol).orElse('.')) {
					continue;
				}

				// find and check the rotated bottom cells(p3 & p4) for the source/target cells(p1 & p2).
				var p1 = new Grid.Cell(sourceRow, sourceCol);
				var p2 = new Grid.Cell(targetRow, targetCol);
				Grid.Cell p3 = cellAt90CwRotation(p1, p2);
				Grid.Cell p4 = cellAt90CwRotation(p2, p3);

				char p3Value = grid.peek(p3.row, p3.col).orElse('.');
				char p4Value = grid.peek(p4.row, p4.col).orElse('.');
				if ('#' == p3Value && '#' == p4Value) {
					count++;
				}
			}
		}

		return count;
	}

	static Grid.Cell cellAt90CwRotation(Grid.Cell c1, Grid.Cell c2) {
		int rowOffset = c2.row - c1.row;
		int colOffset = c2.col - c1.col;
		return new Grid.Cell(c2.row + colOffset, c2.col - rowOffset);
	}

	private static Grid makeGrid(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());
		int rows = lines.size();
		int cols = lines.get(0).length();

		Grid grid = new Grid(rows, cols);
		for (int row = 0; row < rows; row++) {
			String line = lines.get(row);
			for (int col = 0; col < cols; col++) {
				grid.setCell(row, col, line.charAt(col));
			}
		}

		return grid;
	}
}
