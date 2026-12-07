package org.example.aoc2026;

import org.example.domain.AocProblem;
import org.ojalgo.optimisation.Expression;
import org.ojalgo.optimisation.ExpressionsBasedModel;
import org.ojalgo.optimisation.Variable;

import java.util.*;
import java.util.function.ToIntFunction;

public class P7 implements AocProblem {

    public record Location(int type, String name, Integer x, Integer y, String A, String B) {};
    public record Pos(int x, int y) {};

    private Pos solve(HashMap<String, Location> map, String currentLoc) {
        Location loc = map.get(currentLoc);

        if (loc.type == 1) {
            return new Pos(loc.x, loc.y);
        } else if (loc.type == 2){
            Pos p1 = solve(map, loc.A);
            Pos p2 = solve(map, loc.B);
            return new Pos((p1.x + p2.x) / 2, (p1.y + p2.y) / 2);
        } else {
            Pos p = solve(map, loc.A);
            return new Pos(p.x + loc.x, p.y + loc.y);
        }
    }

    private ArrayList<Location> parseLocs(ArrayList<String> input) {
        ArrayList<Location> locations = new ArrayList<>();

        for (String line : input) {
            if (line.contains(" is at ")) {
                String[] parts = line.split(" is at ");
                String[] coords = parts[1].split(",");
                int x = Integer.parseInt(coords[0]);
                int y = Integer.parseInt(coords[1]);
                Location loc = new Location(1, parts[0], x, y, null, null);
                locations.add(loc);
            } else if (line.contains(" is between ")) {
                String[] parts = line.split(" is between ");
                String[] dests = parts[1].split(" and ");
                Location loc = new Location(2, parts[0], null, null, dests[0], dests[1]);
                locations.add(loc);
            } else {
                String[] parts = line.split(" is ");
                String name = parts[0];

                parts = parts[1].split(" from ");
                String[] coords = parts[0].split(",");
                int x = Integer.parseInt(coords[0]);
                int y = Integer.parseInt(coords[1]);

                Location loc = new Location(3, name, x, y, parts[1], null);
                locations.add(loc);
            }
        }

        return locations;
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        ArrayList<Location> locations = parseLocs(input);
        HashMap<String, Location> map = new HashMap<>();
        for (Location loc : locations) {
            map.put(loc.name, loc);
        }

        System.out.println(solve(map, "SHOVEL"));
        return 0;
    }

    private int solveAxis(List<Location> locations, String target, ToIntFunction<Location> rhsGetter) {
        ExpressionsBasedModel model = new ExpressionsBasedModel();
        Map<String, Variable> vars = new HashMap<>();

        for (Location l : locations) {
            vars.computeIfAbsent(l.name, model::newRealVariable);
            if (l.A != null) vars.computeIfAbsent(l.A, model::newRealVariable);
            if (l.B != null) vars.computeIfAbsent(l.B, model::newRealVariable);
        }

        for (int i = 0; i < locations.size(); i++) {
            Location l = locations.get(i);
            Expression c = model.newConstraint("c" + i).level(rhsGetter.applyAsInt(l));
            Variable p = vars.get(l.name);

            if (l.type == 1) {
                c.set(p, 1);
            } else if (l.type == 2) {
                c.set(p, 2);
                c.set(vars.get(l.A), -1);
                c.set(vars.get(l.B), -1);
            } else {
                c.set(p, 1);
                c.set(vars.get(l.A), -1);
            }
        }

        model.getObjective().set(vars.get(target), 1);
        model.minimise();
        return vars.get(target).intValue();
    }

    private Pos solveTarget(List<Location> rules, String target) {
        int minX = solveAxis(rules, target, l -> l.type == 1 || l.type == 3 ? l.x : 0);
        int minY = solveAxis(rules, target, l -> l.type == 1 || l.type == 3 ? l.y : 0);
        return new Pos(minX, minY);
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        System.out.println(solveTarget(parseLocs(input), "X"));
        return 0;
    }
}
