package day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Main {
    static void main() throws IOException {
        List<String> test = Arrays.stream(Files.readAllLines(Path.of("src/main/resources/day2/test.txt"))
                        .stream()
                        .filter(s -> !s.isEmpty())
                        .toList()
                        .getFirst()
                        .split(""))
                .toList();

        List<String> input = Arrays.stream(Files.readAllLines(Path.of("src/main/resources/day2/input.txt"))
                        .stream()
                        .filter(s -> !s.isEmpty())
                        .toList()
                        .getFirst()
                        .split(""))
                .toList();

        solveFirst(input);
        solveSecond(input);
    }

    //012345 678901
    //roygbv roygbv
    public static void solveFirst(List<String> input) {
        Map<String, Integer> stepMap = Map.of("r", 6, "o", 1, "y", 2, "g", 3, "b", 4, "v", 5);
        int position = 0;
        for (String i : input) {
            var currentPosition = position % 6;
            int steps = Math.floorMod(stepMap.get(i) - currentPosition, 6);
            if (steps == 0) {
                steps = 6;
            }
            position = position + steps;
        }
        System.out.println(position);
    }

    //012345 678901
    //roygbv roygbv
    public static void solveSecond(List<String> input) {
        Map<String, Integer> colorPriorityMap = Map.of("r", 1, "o", 6, "y", 5, "g", 4, "b", 3, "v", 2);

        var sortedInput = input.stream()
                .sorted(Comparator.comparingInt(colorPriorityMap::get))
                .toList();

        System.out.println(sortedInput);

        solveFirst(sortedInput);
    }
}
