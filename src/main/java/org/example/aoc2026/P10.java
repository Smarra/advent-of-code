package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class P10 implements AocProblem {

    private final Pos[] xys = new Pos[] {new Pos(-1, 0), new Pos(0, 1), new Pos(1, 0), new Pos(0, -1)};

    private record Pos(int x, int y) {
        private Pos add(Pos xy) {
            return new Pos(x + xy.x, y + xy.y);
        }

        private Pos addPart2(Pos xy, char[][] map) {
            int nx = x + xy.x;
            int ny = y + xy.y;
            if (map[nx][ny] == '#') return this;
            return new Pos(nx, ny);
        }
    }

    private record Broadcast(ArrayList<Pos> locs, int value, int estimate) {}

    private int[][][] computeDistances(char[][] map, ArrayList<Pos> stops) {
        int n = stops.size();
        int[][][] dist = new int[n][map.length][map[0].length];

        for (int i = 0; i < n; i++) {
            for (int[] row : dist[i]) Arrays.fill(row, 1_000_000);
            Pos stop = stops.get(i);
            dist[i][stop.x][stop.y] = 0;

            ArrayDeque<Pos> queue = new ArrayDeque<>();
            queue.offer(stop);

            while (!queue.isEmpty()) {
                Pos p = queue.poll();
                for (Pos xy : xys) {
                    Pos p2 = p.add(xy);
                    if (map[p2.x][p2.y] != '#' && dist[i][p2.x][p2.y] > dist[i][p.x][p.y] + 1) {
                        dist[i][p2.x][p2.y] = dist[i][p.x][p.y] + 1;
                        queue.offer(p2);
                    }
                }
            }
        }
        return dist;
    }

    private int estimate(ArrayList<Pos> locs, int steps, int[][][] dist) {
        int maxRem = 0;
        for (int i = 0; i < locs.size(); i++) {
            Pos p = locs.get(i);
            maxRem = Math.max(maxRem, dist[i][p.x][p.y]);
        }
        return steps + maxRem;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        int lineNr = 0;
        long prod = 1;

        while (lineNr < input.size()) {
            int lineStart = lineNr;
            for (; lineNr < input.size() && !input.get(lineNr).isBlank(); lineNr++) {}
            char[][] map = new char[lineNr - lineStart][];
            ArrayList<Pos> starts = new ArrayList<>();
            ArrayList<Pos> stops = new ArrayList<>();

            for (int i = lineStart; i < lineNr; i++) {
                int x = i - lineStart;
                map[x] = input.get(i).toCharArray();
                for (int y = 0; y < map[x].length; y++) {
                    if (map[x][y] == '@') starts.add(new Pos(x, y));
                    else if (map[x][y] == 'S') stops.add(new Pos(x, y));
                }
            }
            lineNr++;

            int[][][] dist = computeDistances(map, stops);
            long sum = 0;
            for (int i = 0; i < starts.size(); i++) {
                Pos start = starts.get(i);
                sum += dist[i][start.x][start.y];
            }
            prod *= sum;
        }

        return prod;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        int lineNr = 0;
        long prod = 1;

        while (lineNr < input.size()) {
            int lineStart = lineNr;
            for (; lineNr < input.size() && !input.get(lineNr).isBlank(); lineNr++) {}
            char[][] map = new char[lineNr - lineStart][];
            ArrayList<Pos> starts = new ArrayList<>();
            ArrayList<Pos> stops = new ArrayList<>();

            for (int i = lineStart; i < lineNr; i++) {
                int x = i - lineStart;
                map[x] = input.get(i).toCharArray();
                for (int y = 0; y < map[x].length; y++) {
                    if (map[x][y] == '@') starts.add(new Pos(x, y));
                    else if (map[x][y] == 'S') stops.add(new Pos(x, y));
                }
            }
            lineNr++;

            int n = starts.size();
            int[][][] dist = computeDistances(map, stops);

            PriorityQueue<Broadcast> queue = new PriorityQueue<>(Comparator.comparingInt(b -> b.estimate));
            HashMap<ArrayList<Pos>, Integer> visited = new HashMap<>();

            queue.offer(new Broadcast(starts, 0, estimate(starts, 0, dist)));
            visited.put(starts, 0);

            int currentSmallest = Integer.MAX_VALUE;

            while (!queue.isEmpty()) {
                Broadcast b = queue.poll();

                if (b.value > visited.getOrDefault(b.locs, Integer.MAX_VALUE)) {
                    continue;
                }

                if (b.locs.equals(stops)) {
                    currentSmallest = b.value;
                    break;
                }

                for (Pos xy : xys) {
                    ArrayList<Pos> newB = new ArrayList<>(n);
                    for (Pos p : b.locs) {
                        newB.add(p.addPart2(xy, map));
                    }

                    int nextVal = b.value + 1;
                    if (nextVal < visited.getOrDefault(newB, Integer.MAX_VALUE)) {
                        visited.put(newB, nextVal);
                        queue.offer(new Broadcast(newB, nextVal, estimate(newB, nextVal, dist)));
                    }
                }
            }

            prod *= currentSmallest;
        }

        return prod;
    }
}