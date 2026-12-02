package day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {


    public static void main(String[] args) throws IOException {
        List<String> test = Files.readAllLines(Path.of("src/main/resources/day1/test.txt"))
                .stream()
                .filter(s -> !s.isEmpty())
                .toList();

        List<String> input = Files.readAllLines(Path.of("src/main/resources/day1/input.txt"))
                .stream()
                .filter(s -> !s.isEmpty())
                .toList();
        System.out.println("Input: " + input);

        solveFirst(input);
        solveSecond(input);
    }

    public static int solveFirst(List<String> input) {
        Map<String, Integer> idMap = new HashMap<>();

        for (String s : input) {
            if (idMap.containsKey(s)) {
                idMap.put(s, idMap.get(s) + 1);
            } else {
                idMap.put(s, 1);
            }
        }

        return idMap.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::valueOf)
                .reduce((a, b) -> a * b)
                .get();
    }

    public static int solveSecond(List<String> input) {
        Map<String, Integer> idMap = new HashMap<>();

        for (int i = 0; i < input.size(); i++) {
            if (idMap.containsKey(input.get(i))) {
                idMap.put(input.get(i), idMap.get(input.get(i)) + 1);
            }
            else{
                idMap.put(input.get(i), 1);
            }
        }

        System.out.println(idMap);

        var value = idMap.entrySet().stream()
                .sorted((a, b) -> a.getValue() - b.getValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::valueOf)
                .reduce((a, b) -> a * b);

        System.out.println(value);

        return 0;
    }
}
