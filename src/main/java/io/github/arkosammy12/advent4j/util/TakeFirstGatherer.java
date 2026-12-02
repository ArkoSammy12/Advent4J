package io.github.arkosammy12.advent4j.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Gatherer;

public record TakeFirstGatherer<T>(long n) implements Gatherer<T, List<T>, T> {

    public TakeFirstGatherer {
        if (n < 0) {
            throw new IllegalArgumentException(Long.toString(n));
        }
    }

    @Override
    public Supplier<List<T>> initializer() {
        return ArrayList::new;
    }

    @Override
    public Integrator<List<T>, T, T> integrator() {
        return Integrator.of((current, element, downstream) -> {
            if (current.size() >= this.n) {
                return false;
            } else {
                current.add(element);
                downstream.push(element);
                return true;
            }
        });
    }

}
