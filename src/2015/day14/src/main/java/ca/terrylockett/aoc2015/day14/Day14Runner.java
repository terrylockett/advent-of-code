package ca.terrylockett.aoc2015.day14;

import ca.terrylockett.aoccommon.input.PuzzleInput;
import kotlin.streams.jdk8.StreamsKt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Day14Runner {

	static final String INPUT_FILE_NAME = "input.txt";
	private static final Pattern PAT = Pattern.compile(
			"(\\w+) can fly (\\d+) km/s for (\\d+) seconds, but then must rest for (\\d+) seconds.");
	
	private static final int TOTAL_TIME = 2503;

	public static void main(String[] args) throws Exception {
		String input = PuzzleInput.getInput(INPUT_FILE_NAME).orElseThrow();

		System.out.println("2015 day14 part1: " + part1(input, TOTAL_TIME));
		System.out.println("2015 day14 part2: " + part2(input, TOTAL_TIME));
	}
	
	static int part1(String input, int time){
		List<Deer> deers = Day14Runner.parseInput(input);
		int longestDistance = 0;
		for (Deer deer : deers) {
			int fullIterTime = deer.movingTime + deer.restTime;
			
			int completeIters = time / fullIterTime;
			int remainder = time % fullIterTime;
			
			int totalDistance = 0;
			totalDistance += (completeIters *(deer.speed * deer.movingTime));
			
			if (remainder > 0) {
				if (remainder > deer.movingTime) {
					totalDistance += deer.movingTime* deer.speed;
				} else {
					totalDistance += remainder * deer.speed;
				}
			}
			
			
			if (totalDistance > longestDistance) {
				longestDistance = totalDistance;
			}
		}
		return longestDistance;
	}
	
	
	static int part2(String input, int time) {
		List<Deer> deers = Day14Runner.parseInput(input);
		Map<String, Integer> scores = new HashMap<>();
		for (Deer deer : deers) {
			scores.put(deer.name, 0);
		}
		
		int currentLead = 0;
		
		for (int i=0; i< time; i++){
			for (Deer deer : deers) {
				int pos = deer.tick(i);
				if (pos > currentLead) {
					currentLead = pos;
				}
			}
			
			//check who is winning and update score
			for (Deer deer : deers) {
				if (deer.currentPosition == currentLead) {
					scores.put(deer.name, scores.get(deer.name) + 1);
				}
			}
		}
		return scores.values().stream().max(Integer::compareTo).orElseThrow();
	}
	
	static List<Deer> parseInput(String input) {
		List<String> lines = input.lines().collect(Collectors.toList());
		
		List<Deer> deers = new ArrayList<>();
		for (String line : lines) {
			Matcher m = PAT.matcher(line);
			if (!m.find()) {
				throw new RuntimeException("regex didnt match!!");
			}
			
			String name = m.group(1);
			int speed = Integer.parseInt(m.group(2));
			int movingTime = Integer.parseInt(m.group(3));
			int restTime = Integer.parseInt(m.group(4));
			deers.add(new Deer(name, speed, movingTime, restTime));
		}
		
		return deers;
	}
	
	static class Deer {
		final String name;
		final int speed;
		final int movingTime;
		final int restTime;
		
		private int currentPosition = 0;
		private final int totalIntervalTime;
		
		Deer(String name, int speed, int movingTime, int restTime) {
			this.name = name;
			this.speed = speed;
			this.movingTime = movingTime;
			this.restTime = restTime;
			
			this.totalIntervalTime = movingTime + restTime;
		}
		
		int tick(int time){
			time = time % totalIntervalTime;
			if (time <movingTime) {
				currentPosition += speed;
			}
			
			return currentPosition;
		}
	}
}
