package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;

public class P4 implements AocProblem {

    private boolean checkTarget(String line, int n) {
        char[] l = line.toCharArray();
        for (int i = 1; i < Math.ceilDiv(l.length, n); i++) {
            for (int j = 0; j < n && n * i + j < l.length; j++) {
                if (l[n * i + j] != l[j]) {
                    if (l[n * i + j] != '?' && l[j] == '?') {
                        l[j] = l[n * i + j];
                    } else if (!(l[n * i + j] == '?' && l[j] != '?')) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private long getMinSequence(String line) {
        for (int i = 1; i < line.length(); i++) {
            if (checkTarget(line, i)) {
                return i;
            }
        }
        return line.length();
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        long sum = 0;
        for (String line : input) {
            sum += getMinSequence(line);
        }
        return sum;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        long sum = 0;
        StringBuilder str = new StringBuilder();
        for (String line : input) {
            str.append(line);
        }
        sum += getMinSequence(str.toString());
        return sum;
    }
}
