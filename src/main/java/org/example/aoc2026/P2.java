package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;
import java.util.HashMap;

public class P2 implements AocProblem {
    public long getDistance(char[] str) {
        char[] wave = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};
        int ct = 0;
        long distance = 0;


        for (char chr : str) {
            ct++;
            if (ct > 5) {
                ct = ct % 6;
                distance++;
            }
            while (chr != wave[ct])
            {
                ct++;
                if (ct > 5) {
                    ct = ct % 6;
                    distance++;
                }
            }
        }

        return distance * 6 + ct;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        return getDistance(input.get(0).toCharArray());
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        char[] wave = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};
        int ct = 0;
        long distance = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for (char chr : input.get(0).toCharArray()) {
            map.put(chr, map.getOrDefault(chr, 0) + 1);
        }

        System.out.println(map);
        StringBuilder str = new StringBuilder();
        for (int j = 0; j < map.get('r'); j++) {
            str.append('r');
        }
        for (int i = 5; i >= 1; i--) {
            char letter = wave[i];
            if (map.containsKey(letter))
            {
                for (int j = 0; j < map.get(letter); j++) {
                    str.append(letter);
                }
            }
        }

        return getDistance(str.toString().toCharArray());
    }
}
