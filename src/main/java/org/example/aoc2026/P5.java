package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;
import java.util.HashSet;

public class P5 implements AocProblem {

    private record Op(int idx, int A, int B) {
        public static Op extract(String raw) {
            String stripped = raw.substring(1, raw.length() - 1);

            if (stripped.contains("*")) {
                return new Op(1, Integer.parseInt(stripped.substring(1)), 0);
            } else if (stripped.contains("/")) {
                return new Op(2, Integer.parseInt(stripped.substring(1)), 0);
            } else if (stripped.contains("->")) {
                String[] parts = stripped.split("->");
                return new Op(3, Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
            } else if (stripped.equals("oct")) {
                return new Op(4, 0, 0);
            } else if (stripped.equals("bksp")) {
                return new Op(5, 0, 0);
            } else {
                return new Op(0, Integer.parseInt(stripped), 0);
            }
        }

        public int resolve(int value) {
            if (idx == 0) {
                return value * 10 + A;
            } else if (idx == 1) {
                return value * A;
            } else if (idx == 2) {
                return value / A;
            } else if (idx == 3) {
                int res = 0;
                int place = 1;
                do {
                    int digit = value % 10;
                    if (digit == A) {
                        digit = B;
                    }
                    res += digit * place;
                    place *= 10;
                    value /= 10;
                } while (value != 0);
                return res;
            } else if (idx == 4) {
                int res = 0;
                int place = 1;
                while (value != 0) {
                    res += (value % 8) * place;
                    place *= 10;
                    value /= 8;
                }
                return res;
            } else if (idx == 5) {
                return value / 10;
            }

            return 0;
        }

        @Override
        public String toString() {
            switch (idx) {
                case 0: return "[" + A + "]";
                case 1: return "[*" + A + "]";
                case 2: return "[/" + A + "]";
                case 3: return "[" + A + "->" + B + "]";
                case 4: return "[opt]";
                case 5: return "[bksp]";
                default: return "void";
            }
        }
    };

    private void solve(ArrayList<Op> ops, HashSet<Integer> values, int currentNr) {
        for (int i = 0; i < ops.size(); i++) {
            Op op = ops.get(i);
            int value = op.resolve(currentNr);
            if (value > 9999 || values.contains(value)) {
                continue;
            }
            values.add(value);
            solve(ops, values, value);
        }
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        String line = input.get(0);
        String[] parts = line.split(" ");
        ArrayList<Op> ops = new ArrayList<>();
        for (String part : parts) {
            ops.add(Op.extract(part));
        }

        HashSet<Integer> values = new HashSet<>();
        for (int i = 0; i < ops.size(); i++) {
            for (int j = 0; j < ops.size(); j++) {
                for (int k = 0; k < ops.size(); k++) {
                    Op op1 = ops.get(i);
                    Op op2 = ops.get(j);
                    Op op3 = ops.get(k);
                    int value = 0;
                    value = op1.resolve(value);
                    value = op2.resolve(value);
                    value = op3.resolve(value);

                    values.add(value);
                }
            }
        }

        long sum = 0;
        for (long value : values) {
            sum += value;
        }
        return sum;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        String line = input.get(0);
        String[] parts = line.split(" ");
        ArrayList<Op> ops = new ArrayList<>();
        for (String part : parts) {
            ops.add(Op.extract(part));
        }

        HashSet<Integer> values = new HashSet<>();
        solve(ops, values,  0);

        long sum = 0;
        for (long value : values) {
            sum += value;
        }
        return sum;
    }
}
