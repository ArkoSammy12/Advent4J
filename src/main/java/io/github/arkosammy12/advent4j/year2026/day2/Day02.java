package io.github.arkosammy12.advent4j.year2026.day2;

import io.github.arkosammy12.advent4j.Solution;

public final class Day02 implements Solution {

    @Override
    public String getProblemTitle() {
        return "Fulminating Farmland";
    }

    @Override
    public int getYear() {
        return 2026;
    }

    @Override
    public int getDay() {
        return 2;
    }

    @Override
    public long runPart1(String input) {
        long current = 0;
        long distance = 0;
        for (int i = 0; i < input.length(); i++) {
            int destination = getIndexForColor(input.charAt(i));
            if (destination < 0 || destination > 5) {
                break;
            }
            long difference = destination - current;
            current = destination;
            if (difference > 0) {
                distance += difference;
            } else {
                distance += 6 + difference;
            }
        }
        return distance;
    }

    @Override
    public long runPart2(String input) {
        long[] counts = new long[6];
        for (int i = 0; i < input.length(); i++) {
            int index = getIndexForColor(input.charAt(i));
            if (index < 0 || index > 5) {
                break;
            }
            counts[index]++;
        }

        long distance = 0;
        long current = 0;
        for (int i = 0; i < input.length(); i++) {
            int index = getIndexForColor(input.charAt(i));
            if (index < 0 || index > 5) {
                break;
            }
            for (int offset = 0; offset < 6; offset++) {
                int destination = Math.toIntExact((((current - offset) % 6) + 6) % 6);
                if (counts[destination] > 0) {
                    counts[destination]--;
                    current = destination;
                    distance += 6 - offset;
                    break;
                }
            }
        }

        return distance;
    }

    private static int getIndexForColor(char c) {
        return switch (c) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> -1;
        };
    }

    @Override
    public String toString() {
        return Solution.toString(this);
    }
    
}
