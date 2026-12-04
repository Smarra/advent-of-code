package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;

public class P4 implements AocProblem {

    private long counts = Integer.MAX_VALUE;
    private char[] rg = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};

    private int getMinSeq(char[] line) {
        int ct = 1;

        while (ct <= line.length) {
            boolean ok = true;
            for (int i = 0; i < line.length / ct; i++) {
                for (int j = 0; j < ct; j++) {
                    if (line[ct * i + j] != line[j]) {
                        ok = false;
                        break;
                    }
                }
            }

            if (ok == true) {
                for (int i = Math.floorDiv(line.length, ct); i < line.length; i++) {
                    for (int j = 0; j < ct && ct * i + j < line.length; j++) {
                        if (line[ct * i + j] != line[j]) {
                            ok = false;
                            break;
                        }
                    }
                }
            }

            if (ok == true) {
                return ct;
            }

            ct++;
        }

        return line.length;
    }

    private void rec(char[] line, char[] acc, int n) {
        if (n >= acc.length) {
//            System.out.println(acc);
            int min = getMinSeq(acc);
//            System.out.println(min);
            if (min < counts) {
                counts = min;
            }
        } else {
            if (line[n] != '?') {
                acc[n] = line[n];
                rec(line, acc, n + 1);
            } else {
                for (int i = 0; i < rg.length; i++) {
                    acc[n] = rg[i];
                    rec(line, acc, n + 1);
                }
            }
        }
    }

    private long getMin(char[] line) {
        char[] acc = new char[line.length];
        counts = Integer.MAX_VALUE;
        rec(line, acc, 0);
        System.out.println(counts);
        return counts;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        long sum = 0;
        for (String line : input) {
            sum += getMin(line.toCharArray());
        }
        return sum;
    }

    private boolean checkTarget(char[] line, int n) {
        boolean ok = true;
        char[] target = new char[n];
        for (int i = 0; i < n; i++){
            target[i] = line[i];
        }

        for (int i = 0; i < line.length / n; i++) {
            for (int j = 0; j < n; j++) {
                if (line[n * i + j] != target[j]) {
                    if (line[n * i + j] != '?' && target[j] == '?') {
                        target[j] = line[n * i + j];
                    } else if (line[n * i + j] == '?' && target[j] != '?') {
                        // all good
                    }
                    else {
                        ok = false;
                        break;
                    }
                }
            }

            if (!ok) {
                break;
            }
        }

        if (ok == true) {
            for (int i = Math.floorDiv(line.length, n); i < line.length; i++) {
                for (int j = 0; j < n && n * i + j < line.length; j++) {
                    if (line[n * i + j] != target[j]) {
                        if (line[n * i + j] != '?' && target[j] == '?') {
                            target[j] = line[n * i + j];
                        } else if (line[n * i + j] == '?' && target[j] != '?') {
                            // all good
                        }
                        else {
                            ok = false;
                            break;
                        }
                    }
                }

                if (!ok) {
                    break;
                }
            }
        }

        return ok;
    }

    private long getMin2(char[] line) {
        for (int i = 1; i < line.length; i++) {
            if (checkTarget(line, i)) {
                return i;
            }
        }
        return line.length;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        long sum = 0;
        StringBuilder str = new StringBuilder();
        for (String line : input) {
            str.append(line);
        }
        System.out.println(str);
        sum += getMin2(str.toString().toCharArray());
        return sum;
    }
}
