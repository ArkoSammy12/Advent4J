package io.github.arkosammy12.advent4j.util;

public enum SolutionPart {
    FIRST("01", "part1.txt"),
    SECOND("02", "part2.txt");

    private final String numberString;
    private final String inputFileName;

    SolutionPart(String numberString, String inputFileName) {
        this.numberString = numberString;
        this.inputFileName = inputFileName;
    }

    public String getNumberString() {
        return this.numberString;
    }

    public String getInputFileName() {
        return this.inputFileName;
    }

}