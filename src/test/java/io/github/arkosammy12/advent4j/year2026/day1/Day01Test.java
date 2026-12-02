package io.github.arkosammy12.advent4j.year2026.day1;

import io.github.arkosammy12.advent4j.util.SolutionPart;
import io.github.arkosammy12.advent4j.util.SolutionTester;
import org.junit.jupiter.api.Test;

public class Day01Test {

    private static final String SAMPLE = """
                57
                57
                55
                57
                76
                78
                57
                45
                43
                78
                43
                76
                43
                78
                57
                45
                57
                76
                43
                43
                76
                """;

    @Test
    public void testPart1() {
        new SolutionTester(Day01::new, SolutionPart.FIRST, SAMPLE, 186276).run();
    }

    @Test
    public void testPart2() {
        new SolutionTester(Day01::new, SolutionPart.SECOND, SAMPLE, 193050).run();
    }

}
