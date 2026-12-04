package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;

public class P4 implements AocProblem {

    private boolean checkTarget(char[] line, int n) {
        char[] target = new char[n];
        for (int i = 0; i < n; i++){
            target[i] = line[i];
        }

        for (int i = 0; i < Math.ceilDiv(line.length, n); i++) {
            for (int j = 0; j < n && n * i + j < line.length; j++) {
                if (line[n * i + j] != target[j]) {
                    if (line[n * i + j] != '?' && target[j] == '?') {
                        target[j] = line[n * i + j];
                    } else if (!(line[n * i + j] == '?' && target[j] != '?')) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private long getMinSequence(char[] line) {
        for (int i = 1; i < line.length; i++) {
            if (checkTarget(line, i)) {
                return i;
            }
        }
        return line.length;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        long sum = 0;
        for (String line : input) {
            sum += getMinSequence(line.toCharArray());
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
        sum += getMinSequence(str.toString().toCharArray());
        return sum;
    }
}
