package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.*;

public class P11 implements AocProblem {

    private record Interval(long low, long high) {};
    public record If(boolean bigger, long target) {
        public boolean solve(long acc) {
            return (bigger && acc > target) || (!bigger && acc < target);
        }
    };

    public record Assign(boolean first, boolean plus, long otherValue) {
        public long solve(long acc) {
            if (plus) return acc + otherValue;
            else {
                if (first) return acc - otherValue;
                else return otherValue - acc;
            }
        }

        public Assign reverse() {
            if (first || plus) return new Assign(true, !plus, otherValue);
            else return this;
        }
    };

    public record Eq(If iff, Assign assign) {
        public long solve(long acc) {
            if (iff == null || iff.solve(acc)) {
                return assign.solve(acc);
            } else {
                return acc;
            }
        };
    };

    private ArrayList<Eq> getEqs(ArrayList<String> input) {
        ArrayList<Eq> eqs = new ArrayList<>();
        for (String line : input) {
            String[] parts = line.substring(6).split(" if ");

            If iff = null;
            if (parts.length == 2) {
                iff = new If(parts[1].contains(">"), Long.parseLong(parts[1].substring(6)));
            }

            String[] op = parts[0].split(" \\+ | - ");
            Assign assign;
            if (op[0].equals("acc")) {
                assign = new Assign(true, parts[0].contains("+"), Long.parseLong(op[1]));
            } else {
                assign = new Assign(false, parts[0].contains("+"), Long.parseLong(op[0]));
            }

            eqs.add(new Eq(iff, assign));
        }

        return eqs;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        long acc = 2026;
        ArrayList<Eq> eqs = getEqs(input);
        for (Eq eq : eqs) {
            acc = eq.solve(acc);
        }
        return acc;
    }

    private ArrayList<Interval> mergeIntervals(ArrayList<Interval> raw) {
        raw.sort(Comparator.comparingLong(o -> o.low));
        ArrayList<Interval> merged = new ArrayList<>();
        Interval lastInterval = raw.get(0);
        for (int i = 1; i < raw.size(); i++) {
            Interval current = raw.get(i);
            long low = lastInterval.low;
            long high = lastInterval.high;
            long newLow = current.low;
            long newHigh = current.high;

            if (newLow - 1 <= high) {
                lastInterval = new Interval(low, Math.max(high, newHigh));
            } else {
                merged.add(lastInterval);
                lastInterval = current;
            }
        }

        merged.add(lastInterval);
        return merged;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        ArrayList<Eq> eqs = getEqs(input);
        ArrayList<Interval> intervals = new ArrayList<>();
        intervals.add(new Interval(2026, 2026));

        for (int depth = eqs.size() - 1; depth >= 0; depth--) {
            Eq eq = eqs.get(depth);
            Assign rev = eq.assign.reverse();
            ArrayList<Interval> next = new ArrayList<>(intervals.size() * 2);

            for (Interval interval : intervals) {
                long low = interval.low;
                long high = interval.high;
                long auxLow = rev.solve(low);
                long auxHigh = rev.solve(high);
                long newLow = Math.min(auxLow, auxHigh);
                long newHigh = Math.max(auxLow, auxHigh);

                if (eq.iff == null) {
                    next.add(new Interval(newLow, newHigh));
                } else {
                    If iff = eq.iff;
                    boolean lowIf = iff.solve(low);
                    boolean highIf = iff.solve(high);
                    if (!lowIf && !highIf) {
                        next.add(new Interval(low, high));
                    } else if (!lowIf) {
                        next.add(new Interval(low, iff.target));
                    } else if (!highIf) {
                        next.add(new Interval(iff.target, high));
                    }

                    boolean newLowIf = iff.solve(newLow);
                    boolean newHighIf = iff.solve(newHigh);
                    if (newLowIf && newHighIf) {
                        next.add(new Interval(newLow, newHigh));
                    } else if (newLowIf) {
                        next.add(new Interval(newLow, iff.target - 1));
                    } else if (newHighIf) {
                        next.add(new Interval(iff.target + 1, newHigh));
                    }
                }
            }

            intervals = mergeIntervals(next);
        }

        long sum = 0;
        for (Interval iv : intervals) {
            sum += (iv.high - iv.low + 1);
        }

        return sum;
    }
}
