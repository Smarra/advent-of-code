package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.*;
import java.util.stream.Collectors;

public class P1 implements AocProblem {
    @Override
    public long solvePart1(ArrayList<String> input) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (String line : input) {
            Integer nr = Integer.parseInt(line);
            map.put(nr, map.getOrDefault(nr, 0) + 1);
        }

        return map.entrySet()
            .stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue(Comparator.reverseOrder())
                .thenComparing(Map.Entry.comparingByKey()))
            .limit(3)
            .mapToLong(Map.Entry::getKey)
            .reduce(1L, (a, b) -> a * b);
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (String line : input) {
            Integer nr = Integer.parseInt(line);
            map.put(nr, map.getOrDefault(nr, 0) + 1);
        }

        return map.entrySet()
            .stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue()
                .thenComparing(Map.Entry.comparingByKey()))
            .limit(3)
            .mapToLong(Map.Entry::getKey)
            .reduce(1L, (a, b) -> a * b);
    }
}
