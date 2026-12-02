package io.github.arkosammy12.advent4j;

public interface Solution {

    String getProblemTitle();

    int getYear();

    int getDay();

    long runPart1(String input);

    long runPart2(String input);

    static String toString(Solution solution) {
        return "Year %d day %d AoC solution: %s".formatted(solution.getYear(), solution.getDay(), solution.getProblemTitle());
    }
    
}