package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.*;

public class P12 implements AocProblem {
    private record Maps(char[][] recMap, char[][] mundaneMap, HashMap<Pair, Long> dists) {};
    private record Pos(int x, int y) {
        private Pos add(Pos xy) {
            return new Pos(x + xy.x, y + xy.y);
        }

        public boolean isValid(char[][] map) {
            return y >= 0 && y < map.length && x >= 0 && x < map[0].length;
        }

        public boolean isValid(int n, int m) {
            return y >= 0 && y < n && x >= 0 && x < m;
        }
    }
    private record Pair(int A, int B) {};
    private record NodeState(Pos pos, int door) {};
    private record Node(NodeState state, long dist) implements Comparable<Node> {
        @Override
        public int compareTo(Node other) {
            return Long.compare(this.dist, other.dist);
        }
    }
    private record MemoKey(char name, int depth, int startSide, int endSide) {}
    
    private final HashMap<MemoKey, Long> memo = new HashMap<>();
    private final Pos[] xys = new Pos[] {new Pos(-1, 0), new Pos(0, 1), new Pos(1, 0), new Pos(0, -1)};
    
    private long bfs(char[][] map, Pos p, Pos dest) {
        ArrayDeque<Node> queue = new ArrayDeque<>();
        HashMap<Pos, Long> visited = new HashMap<>();

        queue.offer(new Node(new NodeState(p, 0), 0));
        visited.put(p, 0L);

        while (!queue.isEmpty()) {
            Node node = queue.poll();

            if (node.state.pos.equals(dest)) {
                return node.dist;
            }

            for (Pos xy : xys) {
                Pos np = node.state.pos.add(xy);
                if (np.isValid(map) && map[np.x][np.y] == '.' && !visited.containsKey(np)) {
                    visited.put(np, node.dist + 1);
                    queue.add(new Node(new NodeState(np, 0), node.dist + 1));
                }
            }
        }

        return -1;
    }
    private HashMap<Pair, Long> getDists(char[][] map) {
        Pos[] fixed = new Pos[] {
                new Pos(0 ,map[0].length / 2),
                new Pos(map.length / 2 ,map[0].length - 1),
                new Pos(map.length - 1 ,map[0].length / 2),
                new Pos(map.length / 2 ,0)
        };

        HashMap<Pair, Long> dists= new HashMap<>();
        for (int i = 0; i < fixed.length; i++) {
            for (int j = i + 1; j < fixed.length; j++) {
                long dist = bfs(map, fixed[i], fixed[j]);
                if (dist != -1) {
                    dists.put(new Pair(i, j), dist);
                    dists.put(new Pair(j, i), dist);
                }
            }
        }

        return dists;
    };

    private HashMap<Character, Maps> parseMaps(ArrayList<String> input) {
        int idx = 0;
        HashMap<Character, Maps> maps = new HashMap<>();

        while (idx < input.size()) {
            char key = input.get(idx).split(" ")[1].charAt(1);
            idx += 2;

            int x = idx;
            while (!input.get(idx).isEmpty()) { idx++; }

            char[][] recMap = new char[idx - x][];
            for (int i = x; i < idx; i++) {
                recMap[i - x] = input.get(i).toCharArray();
            }
            idx++;

            x = idx;
            while (idx < input.size() && !input.get(idx).isEmpty()) { idx++; }

            char[][] mundaneMap = new char[idx - x][];
            for (int i = x; i < idx; i++) {
                mundaneMap[i - x] = input.get(i).toCharArray();
            }
            idx += 2;

            maps.put(key, new Maps(recMap, mundaneMap, getDists(mundaneMap)));
        }

        return  maps;
    }

    private Pos sidePos(int side, int i, int n) {
        if (side == 0) return new Pos(0, i);
        if (side == 1) return new Pos(i, n - 1);
        if (side == 2) return new Pos(n - 1, i);
        if (side == 3) return new Pos(i, 0);
        return null;
    }
    
    private long dijkstra(HashMap<Character, Maps> maps, char room, int depth, int innerDoor, int outerDoor) {
        if (depth == 0) {
            return maps.get(room).dists.getOrDefault(new Pair(innerDoor, outerDoor), -1L);
        }

        char[][] grid = maps.get(room).recMap;
        int n = grid.length;
        PriorityQueue<Node> pq = new PriorityQueue<>();
        HashSet<NodeState> seen = new HashSet<>();
        HashSet<NodeState> targets = new HashSet<>();

        MemoKey key = new MemoKey(room, depth, innerDoor, outerDoor);
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        for (int i = 0; i < n; i++) {
            pq.offer(new Node(new NodeState(sidePos(innerDoor, i, n), innerDoor), 0L));
            targets.add(new NodeState(sidePos(outerDoor, i, n), outerDoor));
        }

        while (!pq.isEmpty()) {
            Node node = pq.poll();
            NodeState s = node.state;

            if (!s.pos.isValid(n, n)) {
                continue;
            }

            if (!seen.add(s)) {
                continue;
            }

            if (memo.containsKey(key)) {
                return memo.get(key);
            }

            if (targets.contains(s)) {
                memo.put(key, node.dist);
                return node.dist;
            }

            char subRoom = grid[s.pos.x][s.pos.y];
            for (int newDoor = 0; newDoor < 4; newDoor++) {
                if (newDoor != s.door) {
                    long cost = dijkstra(maps, subRoom, depth - 1, s.door, newDoor);
                    if (cost != -1L) {
                        pq.offer(new Node(new NodeState(s.pos, newDoor), node.dist + cost));
                    }
                }
            }

            Pos nextPos = s.pos.add(xys[s.door]);
            int oppDoor = (s.door + 2) % 4;
            pq.offer(new Node(new NodeState(nextPos, oppDoor), node.dist + 1));
        }

        memo.put(key, -1L);
        return -1;
    }


    @Override
    public long solvePart1(ArrayList<String> input) {
        HashMap<Character, Maps> maps = parseMaps(input);
        return dijkstra(maps, 'T', 9, 3, 1);
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        return 0;
    }
}
