package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;

public class P9 implements AocProblem {

    private record Pos(int x, int y) {
        public Pos add(Pos newPos) {
            return new Pos(x + newPos.x, y + newPos.y);
        }

        private boolean possibleConnections(char[][] map, int xy) {
            int n = map.length;
            int m = map[0].length;

            if (x < 0 || x >= n || y < 0 || y >= m || map[x][y] == '#') {
                return false;
            }

            if (map[x][y] == '.') {
                return true;
            }

            if (xy == 0 && (map[x][y] == '|' || map[x][y] == 'F' || map[x][y] == '7')) return true;
            if (xy == 2 && (map[x][y] == '|' || map[x][y] == 'L' || map[x][y] == 'J')) return true;
            if (xy == 1 && (map[x][y] == '-' || map[x][y] == '7' || map[x][y] == 'J')) return true;
            if (xy == 3 && (map[x][y] == '-' || map[x][y] == 'F' || map[x][y] == 'L')) return true;

            return false;
        }
    };

    private Pos[] xys = new Pos[] {
            new Pos(-1, 0),
            new Pos(0, 1),
            new Pos(1, 0),
            new Pos(0, -1)
    };

    private void printMap(char[][] map) {
        int n = map.length;
        int m = map[0].length;

        System.out.println();
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < m; y++) {
                System.out.print(map[x][y]);
            }
            System.out.println();
        }
        System.out.println();
    }

    private char getNewSymbol(char[][] map, int p1, int p2) {
        if (p1 > p2) {
            int aux = p1;
            p1 = p2;
            p2 = aux;
        }

        if (p1 == 0 && p2 == 1) return 'L';
        if (p1 == 0 && p2 == 2) return '|';
        if (p1 == 0 && p2 == 3) return 'J';
        if (p1 == 1 && p2 == 2) return 'F';
        if (p1 == 1 && p2 == 3) return '-';
        else return '7'; // (p1 == 2 && p2 == 3)
    }

    private char getPossibleNewSymbol(char[][] map, int x, int y) {
        ArrayList<Integer> possibleConnectionsDots = new ArrayList<>();
        ArrayList<Integer> possibleConnectionsSymbols = new ArrayList<>();
        Pos currentPos = new Pos(x, y);

        for (int i = 0; i < 4; i++) {
            Pos possiblePos = currentPos.add(xys[i]);
            if (possiblePos.possibleConnections(map, i)) {
                if (map[possiblePos.x][possiblePos.y] == '.') {
                    possibleConnectionsDots.add(i);
                } else {
                    possibleConnectionsSymbols.add(i);
                }
            }
        }

        if (possibleConnectionsDots.size() + possibleConnectionsSymbols.size() > 2) {
            possibleConnectionsDots.clear();
        }

        if (possibleConnectionsDots.size() + possibleConnectionsSymbols.size() == 2) {
            ArrayList<Integer> connections = new ArrayList<>();
            connections.addAll(possibleConnectionsDots);
            connections.addAll(possibleConnectionsSymbols);
            int p1 = connections.get(0);
            int p2 = connections.get(1);
            return getNewSymbol(map, p1, p2);
        }

        return '.';
    }

    private boolean completeMap(char[][] map) {
        boolean changed = false;

        int n = map.length;
        int m = map[0].length;

        for (int x = 0; x < n; x++) {
            for (int y = 0; y < m; y++) {
                if (map[x][y] == '.') {
                    map[x][y] = getPossibleNewSymbol(map, x, y);
                    if (map[x][y] !='.') {
//                        printMap(map);
                        changed = true;
                    }
                }
            }
        }

        return changed;
    }

    private long score(char[][] map) {
        long result = 0;
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[0].length; x++) {
                if (map[x][y] != '.' && map[x][y] != '#') {
                    long value = (x + 1) + y * 1000;
                    if (map[x][y] == '|') value *= 2;
                    if (map[x][y] == '-') value *= 3;
                    if (map[x][y] == 'F') value *= 5;
                    if (map[x][y] == '7') value *= 7;
                    if (map[x][y] == 'L') value *= 11;
                    if (map[x][y] == 'J') value *= 13;

                    result += value;
                }
            }
        }

        return result;
    }

    private char[] getPossibleSymbols(char[][] map, int x, int y) {
        ArrayList<Integer> possibleConnectionsDots = new ArrayList<>();
        ArrayList<Integer> possibleConnectionsSymbols = new ArrayList<>();
        Pos currentPos = new Pos(x, y);

        for (int i = 0; i < 4; i++) {
            Pos possiblePos = currentPos.add(xys[i]);
            if (possiblePos.possibleConnections(map, i)) {
                if (map[possiblePos.x][possiblePos.y] == '.') {
                    possibleConnectionsDots.add(i);
                } else {
                    possibleConnectionsSymbols.add(i);
                }
            }
        }

        if (possibleConnectionsSymbols.size() >= 3) {
            return new char[0];
        } else if (possibleConnectionsSymbols.size() == 2) {
            char[] result = new char[1];
            result[0] = getNewSymbol(map, possibleConnectionsSymbols.get(0), possibleConnectionsSymbols.get(1));
            return result;
        } else if (possibleConnectionsSymbols.size() == 1) {
            char[] result = new char[possibleConnectionsDots.size()];
            int p1 = possibleConnectionsSymbols.get(0);
            for (int i = 0; i < possibleConnectionsDots.size(); i++) {
                int p2 = possibleConnectionsDots.get(i);
                result[i] = getNewSymbol(map, p1, p2);
            }
            return result;
        } else if ( possibleConnectionsDots.size() >= 2){
            int n = possibleConnectionsDots.size();
            char[] result = new char[n * (n - 1) / 2];
            int ct = 0;
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    int p1 = possibleConnectionsDots.get(i);
                    int p2 = possibleConnectionsDots.get(j);
                    result[ct++] = getNewSymbol(map, p1, p2);
                }
            }
            return result;
        }

        return  new char[0];
    }



    @Override
    public long solvePart1(ArrayList<String> input) {
        char[][] map = new char[input.size()][];
        int ct = 0;
        for (String line : input) {
            map[ct++] = line.toCharArray();
        }

        while (completeMap(map));
        return score(map);
    }

    private boolean rec(char[][] map) {
        while (completeMap(map));

        int nextX = -1, nextY = -1;
        for (int x = 0; x < map.length; x++) {
            for (int y = 0; y < map[0].length; y++) {
                if (map[x][y] == '.') {
                    if (getPossibleSymbols(map, x, y).length == 0) return false;
                    if (nextX == -1) {
                        nextX = x;
                        nextY = y;
                    }
                }
            }
        }

        if (nextX == -1) {
            System.out.println(score(map));
            return true;
        }

        for (char symbol : getPossibleSymbols(map, nextX, nextY)) {
            char[][] copy = new char[map.length][];
            for (int i = 0; i < map.length; i++) {
                copy[i] = map[i].clone();
            }
            copy[nextX][nextY] = symbol;

            if (rec(copy)) return true;
        }

        return false;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        char[][] map = new char[input.size()][];
        int ct = 0;
        for (String line : input) {
            map[ct++] = line.toCharArray();
        }

        rec(map);
        return 0;
    }
}
