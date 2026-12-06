package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class P6 implements AocProblem {

    @Override
    public long solvePart1(ArrayList<String> input) {
        HashMap<Integer, ArrayList<Integer>> nodes = new HashMap<>();
        Integer largestNumber = 0;

        for (String line : input) {
            String[] parts = line.split("-");

            Integer key = Integer.parseInt(parts[0]);
            if (key > largestNumber) {
                largestNumber = key;
            }
            String[] values = parts[1].split(",");
            for (String value : values) {
                Integer val = Integer.parseInt(value);
                if (val > largestNumber) {
                    largestNumber = val;
                }

                if (nodes.containsKey(key)) {
                    nodes.get(key).add(val);
                } else {
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(val);
                    nodes.put(key, list);
                }

                if (nodes.containsKey(val)) {
                    nodes.get(val).add(key);
                } else {
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(key);
                    nodes.put(val, list);
                }
            }
        }

        ArrayList<Integer> starts = new ArrayList<>();
        for (Integer key : nodes.keySet()) {
            if (nodes.get(key).size() == 2) {
                starts.add(key);
            }
        }

        Integer depth = (int) Math.sqrt((double) largestNumber);
        Integer halfDepth = Math.floorDiv(depth, 2);

        HashSet<Integer> findMiddle = new HashSet<>();
        System.out.println(halfDepth);
        halfDepth = 39;
        for (Integer start : starts) {
            HashSet<Integer> visited = new HashSet<>();
            ArrayList<Integer> toVisid = new ArrayList<>();
            toVisid.add(start);

            for (int i = 0; i <= halfDepth; i++) {
                ArrayList<Integer> acc = new ArrayList<>();
                while (!toVisid.isEmpty()) {
                    Integer currNode = toVisid.getFirst();
                    toVisid.removeFirst();

                    if (!visited.contains(currNode)) {
                        visited.add(currNode);
                        for (Integer neigh : nodes.get(currNode)) {
                            if (!visited.contains(neigh)) {
                                acc.add(neigh);
                            }
                        }
                    }
                }

                toVisid.addAll(acc);
            }

            if (findMiddle.isEmpty()) {
                findMiddle.addAll(toVisid);
            } else {
                HashSet inters = new HashSet();
                for (Integer node : toVisid) {
                    if (findMiddle.contains(node)) {
                        inters.add(node);
                    }
                }

                findMiddle = inters;
            }
        }
        System.out.println(findMiddle);
        ArrayList<Integer> list = new ArrayList<>(findMiddle);
        return list.getFirst();
    }

    private ArrayList<Integer> getUnvisitedNeighs(HashMap<Integer, ArrayList<Integer>> nodes, HashSet<Integer> visited, int node) {
        ArrayList<Integer> neighs = new ArrayList<>();
        for (Integer neigh : nodes.get(node)) {
            if (!visited.contains(neigh)) {
                neighs.add(neigh);
            }
        }

        return neighs;
    }

    private Integer getCommon(HashMap<Integer, ArrayList<Integer>> nodes, HashSet<Integer> visited, int node1, int node2) {
        HashSet<Integer> neighs = new HashSet<>();
        for (Integer neigh : nodes.get(node1)) {
            if (!visited.contains(neigh)) {
                neighs.add(neigh);
            }
        }

        for (Integer neigh : nodes.get(node2)) {
            if (!visited.contains(neigh) && neighs.contains(neigh)) {
                return neigh;
            }
        }

        return 0;
    }

    public int[][] transposeUp(int[][] map) {
        int n = map.length;
        int[][] newMap = new int[map.length][map[0].length];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                newMap[i][j] = map[n - i - 1][j];
            }
        }

        return newMap;
    }

    public int[][] transposeRight(int[][] map) {
        int n = map.length;
        int[][] newMap = new int[map.length][map[0].length];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                newMap[i][j] = map[i][n - j - 1];
            }
        }

        return newMap;
    }

    public int[][] rotate(int[][] map) {
        int n = map.length;
        int[][] newMap = new int[map.length][map[0].length];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                newMap[j][n - i - 1] = map[i][j];
            }
        }

        return newMap;
    }

    public void printMap(int[][] map) {
        int n = map.length;
        System.out.println();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }

    public String checkMap(int[][] map, int value) {
        /*
        The light with ID 1 goes at coordinates 47,30.
The light with ID 2 goes at coordinates 29,59.
The light with ID 3 goes at coordinates 56,35.
         */
        int d1x = 47 - 29;
        int d1y = 30 - 59;
        int d2x = 29 - 56;
        int d2y = 59 - 35;
        int d3x = 56 - 47;
        int d3y = 35 - 30;

        int p1x = 0, p2x = 0, p3x = 0, p1y = 0, p2y = 0, p3y = 0;
        int n = map.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (map[i][j] == 1) {
                    p1x = i;
                    p1y = j;
                }
                if (map[i][j] == 2) {
                    p2x = i;
                    p2y = j;
                }
                if (map[i][j] == 3) {
                    p3x = i;
                    p3y = j;
                }
            }
        }
//
//        if (p1x - p2x == d1x && p1y - p2y == d1y && p2x - p3x == d2x && p2y - p3y == d2y && p3x - p1x == d3x && p3y - p1y == d3y) {
//            for (int i = 0; i < n; i++) {
//                for (int j = 0; j < n; j++) {
//                    if (map[i][j] == value) {
//                        System.out.println("HERE");
//                        System.out.println((11 - p1x + i) + "," + (20 - p1y + j));
//                        return (11 + p1x - i) + "," + (20 + p1y - j);
//                    }
//                }
//            }
//        }

        if (p1x - p2x == d1x && p1y - p2y == d1y && p2x - p3x == d2x && p2y - p3y == d2y && p3x - p1x == d3x && p3y - p1y == d3y) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (map[i][j] == value) {
                        System.out.println("HERE");
                        System.out.println((47 - p1x + i) + "," + (30 - p1y + j));
                        return (47 + p1x - i) + "," + (30 + p1y - j);
                    }
                }
            }
        }

        return null;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        HashMap<Integer, ArrayList<Integer>> nodes = new HashMap<>();

        for (String line : input) {
            String[] parts = line.split("-");

            Integer key = Integer.parseInt(parts[0]);
            String[] values = parts[1].split(",");
            for (String value : values) {
                Integer val = Integer.parseInt(value);

                if (nodes.containsKey(key)) {
                    nodes.get(key).add(val);
                } else {
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(val);
                    nodes.put(key, list);
                }

                if (nodes.containsKey(val)) {
                    nodes.get(val).add(key);
                } else {
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(key);
                    nodes.put(val, list);
                }
            }
        }

        int size = 41;
        int[][] map = new int[size][size];
        for (int i = 0; i < size; i++) {
            map[i] = new int[size];
        }

//        map[147][130] = 1;
//        map[129][159] = 2;
//        map[156][135] = 3;

//        map[11][20] = 1;
//        map[10][22] = 2;
//        map[12][22] = 3;

        Integer start = 0;
        for (Integer key : nodes.keySet()) {
            if (nodes.get(key).size() == 2) {
                start = key;
            }
        }

        System.out.println(start);
        HashSet<Integer> visited = new HashSet<>();
        for (int i = 0; i < 1; i++) {
            map[i][i] = start;
            visited.add(start);

            Integer node1 = 0;
            Integer node2 = 0;
            for (Integer neigh : nodes.get(start)) {
                if (!visited.contains(neigh)) {
                    if (node1 == 0) node1 = neigh;
                    else node2 = neigh;
                }
            }

            for (int j = i + 1; j < size; j++) {
                map[i][j] = node1;
                visited.add(node1);
                for (Integer neigh : nodes.get(node1)) {
                    if (!visited.contains(neigh) && nodes.get(neigh).size() <= 3) {
                        node1 = neigh;
                        break;
                    }
                }
            }

            for (int j = i + 1; j < size; j++) {
                map[j][i] = node2;
                visited.add(node2);
                for (Integer neigh : nodes.get(node2)) {
                    if (!visited.contains(neigh) && nodes.get(neigh).size() <= 3) {
                        node2 = neigh;
                        break;
                    }
                }
            }
        }

        for (int i = 1; i < size; i++) {
            for (int j = 1; j < size; j++) {
                map[i][j] = getCommon(nodes, visited, map[i - 1][j], map[i][j - 1]);
                visited.add(map[i][j]);
            }
        }
        int value = 2026;
        for (int i = 0; i <= 4; i++) {
            if (checkMap(map, value) != null) {
                break;
            }

           int[][] tu = transposeUp(map);
           if (checkMap(tu, value) != null) {
               break;
           }

           int[][] tr = transposeRight(map);
            if (checkMap(tr, value) != null) {
                break;
            }

           int[][] tur = transposeUp(transposeRight(map));
            if (checkMap(tur, value) != null) {
                break;
            }

           map = rotate(map);
       }

        return 0;
    }
}
