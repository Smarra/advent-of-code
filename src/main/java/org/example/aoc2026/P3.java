package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;

public class P3 implements AocProblem {

    private boolean checkPrecise(char[][] map, int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4) {
        if (x1 >= map.length || x2 >= map.length || x3 >= map.length || x4 >= map.length) {
            return false;
        }
        if (y1 >= map[0].length || y2 >= map[0].length || y3 >= map[0].length || y4 >= map[0].length) {
            return false;
        }
        if (x1 < 0 || x2 < 0 || x3 < 0|| x4 < 0) {
            return false;
        }
        if (y1 < 0 || y2 < 0 || y3 < 0 || y4 < 0) {
            return false;
        }
        return map[x1][y1] == '#' && map[x2][y2] == '#' && map[x3][y3] == '#' && map[x4][y4] == '#';
    }

    private boolean check(char[][] map, int x, int y, int diag) {
        return checkPrecise(map, x, y, x + diag, y, x, y + diag, x + diag, y + diag);
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        char[][] map = new char[input.size()][];
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);
            map[i] = line.toCharArray();
        }

        int n = map.length;
        int m = map[0].length;
        int diag = Math.max(n, m);
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = 1; k <= diag; k++) {
                    for (int tilt = 0; tilt < k; tilt++) {
                        int x1 = i;
                        int y1 = j;

                        int x2 = i + tilt;
                        int y2 = j + k - tilt;

                        int x3 = i + k;
                        int y3 = j + k - 2 * tilt;

                        int x4 = i + k - tilt;
                        int y4 = j - tilt;

                        if (checkPrecise(map, x1, y1, x2, y2, x3, y3, x4, y4)) {
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        char[][] map = new char[input.size()][];
        for (int i = 0; i < input.size(); i++) {
            String line = input.get(i);
            map[i] = line.toCharArray();
        }

        int n = map.length;
        int m = map[0].length;
        int diag = Math.min(n, m);
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = 1; k <= diag; k++) {
                    if (check(map, i, j, k)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
