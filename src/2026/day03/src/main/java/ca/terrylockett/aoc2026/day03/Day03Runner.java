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
		//System.out.println("2026 day03 part2: " + part2(input));
	}
	
	static int part1(String input) {
		Grid grid = makeGrid(input);
		
		int count = 0;
		var itr = grid.cellIterator();
		while (itr.hasNext()) {
			var cell = itr.next();
			if (grid.peekNeighbour(cell.row, cell.col, Grid.Direction.E).isEmpty()){
				continue; //right edge
			}
			if (grid.peekNeighbour(cell.row, cell.col, Grid.Direction.S).isEmpty()){
				continue; //bottom edge
			}
			count += countSquaresForCell(grid, cell);
		}
		
		return count;
	}
	
	static int countSquaresForCell(Grid grid, Grid.Cell cell) {
		int sourceRow = cell.row;
		int sourceCol = cell.col;
		if ('#' != grid.getCell(sourceRow, sourceCol)) {
			return 0;
		}
		
		int count = 0;
		for (int targetCol = sourceCol+1; targetCol<grid.getColCount(); targetCol++){
			if ('#' != grid.getCell(sourceRow, targetCol)) {
				continue;
			}
			//found horizontal pair.
			int distance = targetCol - sourceCol;
			int targetRow = sourceRow + distance;
			if (targetRow >= grid.getRowCount()) {
				continue;
			}

			//now check if the target row also has '#' in both columns
			if ('#' == grid.getCell(targetRow, sourceCol)) {
				if ('#' == grid.getCell(targetRow, targetCol)) {
					count++;
				}
			}
		}
		
		return count;
	}
	
	private static Grid makeGrid(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());
		int rows = lines.size();
		int cols = lines.get(0).length();
		
		Grid grid = new Grid(rows, cols);
		for (int row = 0; row < rows; row++) {
			String line = lines.get(row);
			for (int col=0; col <cols; col++) {
				grid.setCell(row, col, line.charAt(col));
			}
		}
		
		return grid;
	}
}
