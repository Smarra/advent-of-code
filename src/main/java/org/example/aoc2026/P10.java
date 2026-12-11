package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;

public class P10 implements AocProblem {

    private Pos[] xys = new Pos[] {new Pos(-1, 0), new Pos(0, 1), new Pos(1, 0), new Pos(0, -1)};
    private record Pos(int x, int y) {
        private Pos add(Pos newPos) {
            return new Pos(x + newPos.x, y + newPos.y);
        }
    };

    private void printMap(int[][] map) {
        System.out.println();
        for (int[] row : map) {
            for (int value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
        System.out.println();
    }

    private boolean isValid(int[][] map, Pos p) {
        return p.x >= 0 && p.x < map.length && p.y >=0 && p.y < map[0].length && map[p.x][p.y] >= 0;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        int lineNr = 0;
        long prod = 1;

        while(lineNr < input.size()) {
            int lineStart = lineNr;
            for (; lineNr < input.size() && !input.get(lineNr).isBlank(); lineNr++) {}
            int[][] map = new int[lineNr - lineStart][];
            ArrayList<Pos> starts = new ArrayList<>();
            ArrayList<Pos> stops = new ArrayList<>();
            for (int i = lineStart; i < lineNr; i++) {
                int x = i - lineStart;
                char[] line = input.get(i).toCharArray();
                map[x] = new int[line.length];
                for (int y = 0; y < map[x].length; y++) {
                    if (line[y] == '@') {
                        starts.add(new Pos(x, y));
                        map[x][y] = 1;
                    } else if (line[y] == '.') {
                        map[x][y] = 0;
                    } else if (line[y] == '#') {
                        map[x][y] = -1;
                    } else if (line[y] == 'S') {
                        stops.add(new Pos(x, y));
                    }
                }
            }
            lineNr++;

            long sum = 0;
            for (int i = 0; i < starts.size(); i++) {
                   Pos start = starts.get(i);
                   Pos stop = stops.get(i);
                   ArrayList<Pos> queue = new ArrayList<>();
                   queue.add(start);

                   while (!queue.isEmpty()) {
                       Pos p = queue.getFirst();
                       queue.removeFirst();

                       for (Pos xy : xys) {
                           Pos p2 = p.add(xy);
                           if (isValid(map, p2) && map[p2.x][p2.y] == 0) {
                               map[p2.x][p2.y] = map[p.x][p.y] + 1;
                               queue.add(p2);
                           }
                       }
                   }

                   sum += map[stop.x][stop.y] - 1;
            }
            prod *= sum;

            printMap(map);
        }


        return prod;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        return 0;
    }
}
