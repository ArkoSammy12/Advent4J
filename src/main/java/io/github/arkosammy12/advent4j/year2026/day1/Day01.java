package io.github.arkosammy12.advent4j.year2026.day1;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import io.github.arkosammy12.advent4j.Solution;
import io.github.arkosammy12.advent4j.util.TakeFirstGatherer;

public final class Day01 implements Solution {

    @Override
    public String getProblemTitle() {
        return "Dusty Shed";
    }

    @Override
    public int getYear() {
        return 2026;
    }

    @Override
    public int getDay() {
        return 1;
    }

    @Override
    public long runPart1(String input) {
        return runCommon(input, true);
    }

    @Override
    public long runPart2(String input) {
        return runCommon(input, false);
    }

    private static long runCommon(String input, boolean reversed) {
        return input.lines()
                .map(Long::valueOf)
                .<Map<Long, Long>>reduce(new HashMap<>(), (map, id) -> {
                    map.compute(id, (_, v) -> v == null ? 1 : v + 1);
                    return map;
                }, (_, map2) -> map2)
                .entrySet()
                .stream()
                .sorted(reversed ? Comparator.<Map.Entry<Long, Long>>comparingLong(Map.Entry::getValue).reversed() : Comparator.comparingLong(Map.Entry::getValue))
                .gather(new TakeFirstGatherer<>(3))
                .map(Map.Entry::getKey)
                .reduce((first, second) -> first * second)
                .orElse(0L);
    }

    @Override
    public String toString() {
        return Solution.toString(this);
    }

}
