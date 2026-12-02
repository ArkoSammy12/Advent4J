package io.github.arkosammy12.advent4j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.arkosammy12.advent4j.year2026.day1.Day01;
import io.github.arkosammy12.advent4j.year2026.day2.Day02;

public final class SolutionRegistry {

    private final Map<Integer, Map<Integer, Supplier<Solution>>> solutionMap;

    public SolutionRegistry() {
        List<Supplier<Solution>> solutionList = List.of(
            Day01::new,
            Day02::new
        );

        this.solutionMap = new HashMap<>();
        for (Supplier<Solution> supplier : solutionList) {
            Solution solution = supplier.get();
            int year = solution.getYear();
            int day = solution.getDay();
            
            Map<Integer, Supplier<Solution>> dayMap;
            if (this.solutionMap.containsKey(year)) {
                dayMap = this.solutionMap.get(year);
            } else {
                dayMap = new HashMap<>();
                this.solutionMap.put(year, dayMap);
            }

            dayMap.put(day, supplier);
        }
    }

    public Optional<Supplier<Solution>> getSolution(int year, int day) {
        return Optional.ofNullable(this.solutionMap.get(year)).map(dayMap -> dayMap.get(day));
    }

}
