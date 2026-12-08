package org.example.aoc2026;

import org.example.domain.AocProblem;

import java.util.ArrayList;
import java.util.stream.StreamSupport;

public class P8 implements AocProblem {

    private String seedFull(String input, long maxLength) {
        long n;
        for (long i = 1; ; i++) {
            long val = (i - 1) * i / 2;
            if (val >= maxLength) {
                n = val;
                break;
            }
        }

        char[] s = input.toCharArray();
        StringBuilder str = new StringBuilder();
        str.append(s);
        int p = -1;
        for (int size = 1; size <= n; size++) {
            StringBuilder aux = new StringBuilder();
            p++;
            if (p >= s.length) {
                p = 0;
            }

            for (int i = 0; i < size; i++) {
                aux.append(s[(p + i) % s.length]);
            }

            str.append(aux.reverse());
            s = str.toString().toCharArray();
        }

        return str.toString();
    }

    private String seedNthElement(String input, long n) {
        long maxLength = n * 2 - 1;
        StringBuilder str = new StringBuilder((int) maxLength + 10000);
        str.append(input);
        int p = -1;
        for (int size = 1; str.length() < maxLength; size++) {
            int len = str.length();
            p++;
            if (p >= str.length()) {
                p = 0;
            }

            StringBuilder aux = new StringBuilder();
            for (int i = 0; i < size; i++) {
                aux.append(str.charAt((p + i) % len));
            }

            str.append(aux.reverse());
        }

        String sub = str.toString().substring((int) n - 1, (int) maxLength);
        return new StringBuilder(sub).reverse().toString();
    }

    @Override
    public long solvePart1(ArrayList<String> input) {
        String s = input.get(0).split(": ")[1];
        int start = Integer.parseInt(input.get(1).split(": ")[1]);
        int length = Integer.parseInt(input.get(2).split(": ")[1]);

        String str = seedFull(s, start + length);
        System.out.println(str.toString().substring(start - 1, start + length - 1));
        return 0;
    }

    @Override
    public long solvePart2(ArrayList<String> input) {
        String s = input.get(0).split(": ")[1];
        long start = Integer.parseInt(input.get(1).split(": ")[1]);
        long length = Integer.parseInt(input.get(2).split(": ")[1]);
        start += 100000000000000L;


        long n = 1;
        for (long i = 1; ; i++) {
            long val = s.length() + (i - 1) * i / 2;
            if (val < start) {
                n = i;
            } else {
                break;
            }
        }

        long n1 = s.length() + (n - 1) * n / 2;
        long n2 = s.length() + n * (n + 1) / 2;
        String s1 = seedNthElement(s, n);
        String s2 = seedNthElement(s, n + 1);

        if (start + length < n2) {
            System.out.println(s1.substring((int) (start - n1 - 1), (int) (start + length - n1 - 1)));
        } else {
            long diff = n2 - start + 1;
            String ps1 = s1.substring(s1.length() - (int) diff);
            String ps2 = s2.substring(0, (int) (length - diff));
            System.out.println(ps1.concat(ps2));

        }

//        String target = seed(s, start + length);
//        for (int i = 1; i < 2; i++) {
//            int x = s.length() + (i - 1) * i / 2;
//            int y = s.length() + (i + 1) * i / 2;
//            String tr = target.substring(x, y);
//            System.out.println(tr);
//
//            String cmp = seedMax(s, i);
//            System.out.println(cmp);
//            if (!cmp.equals(tr)) {
//                System.out.println("Diff found! " + i);
//            }
//        }

        return 0;
    }
}
