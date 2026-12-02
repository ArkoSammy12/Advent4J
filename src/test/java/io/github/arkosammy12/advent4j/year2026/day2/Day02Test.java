package io.github.arkosammy12.advent4j.year2026.day2;

import org.junit.jupiter.api.Test;

import io.github.arkosammy12.advent4j.util.SolutionPart;
import io.github.arkosammy12.advent4j.util.SolutionTester;

public class Day02Test {

    @Test
    public void testPart1() {
        SolutionTester tester = new SolutionTester(Day02::new);
        tester.runPart1("obbvb", 16);
        tester.runPart1("roygbv", 11);
        tester.runPart1("vbgyor", 30);
        tester.runPart1("vvvvvv", 35);
        tester.runInput(SolutionPart.FIRST);
    }

    @Test
    public void testPart2() {
        SolutionTester tester = new SolutionTester(Day02::new);
        tester.runPart2("rybryb", 32);
        tester.runPart2("vrvbvg", 33);
        tester.runPart2("groovyyoyo", 55);
        tester.runPart2("roygbvroygbvroygbv", 103);
        tester.runInput(SolutionPart.SECOND);
    }

}
