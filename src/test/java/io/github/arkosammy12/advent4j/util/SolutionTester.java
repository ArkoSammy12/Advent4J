package io.github.arkosammy12.advent4j.util;

import io.github.arkosammy12.advent4j.Solution;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.*;

public final class SolutionTester {

    private final Supplier<Solution> solutionSupplier;
    private final SolutionPart solutionPart;
    private final String sample;
    private final long expectedSampleResult;

    public SolutionTester(Supplier<Solution> solutionSupplier, SolutionPart solutionPart, String sample, long expectedSampleResult) {
        this.solutionSupplier = solutionSupplier;
        this.sample = sample;
        this.solutionPart = solutionPart;
        this.expectedSampleResult = expectedSampleResult;
    }

    public void run() {
        long actualSampleResult = switch (this.solutionPart) {
            case FIRST -> this.solutionSupplier.get().runPart1(this.sample);
            case SECOND -> this.solutionSupplier.get().runPart2(this.sample);
        };

        assertEquals(this.expectedSampleResult, actualSampleResult, () -> "Expected '%d' for sample result of part %s of solution '%s', got '%d'".formatted(this.expectedSampleResult, this.solutionPart.getNumberString(), this.solutionSupplier.get(), actualSampleResult));

        URL inputDirectoryUrl = this.getClass().getClassLoader().getResource(getInputDirectoryForSolution(this.solutionSupplier.get()));
        assumeFalse(inputDirectoryUrl == null, () -> "Could not find input directory for solution '%s'".formatted(this.solutionSupplier.get()));

        Path inputDirectoryPath;
        try {
            inputDirectoryPath = Paths.get(inputDirectoryUrl.toURI());
        } catch (URISyntaxException e) {
            abort("Could not get input directory path for solution '%s': %s".formatted(this.solutionSupplier.get(), e));
            return;
        }

        assumeTrue(Files.exists(inputDirectoryPath), () -> "The input directory path %s for solution '%s' does not exist!".formatted(inputDirectoryPath, this.solutionSupplier.get()));
        assumeTrue(Files.isDirectory(inputDirectoryPath), () -> "The input path %s for solution '%s' is not a directory!".formatted(inputDirectoryPath, this.solutionSupplier.get()));


        Path partInputPath = inputDirectoryPath.resolve(this.solutionPart.getInputFileName());
        assumeTrue(Files.exists(partInputPath), () -> "Could not find '%s' for solution '%s'!".formatted(this.solutionPart.getInputFileName(), this.solutionSupplier.get()));
        assumeTrue(Files.isRegularFile(partInputPath), () -> "The '%s' for solution '%s' is not a regular file!".formatted(this.solutionPart.getInputFileName(), this.solutionSupplier.get()));

        String input;
        try {
            input = Files.readString(partInputPath);
        } catch (IOException e) {
            abort("Failed to read input from '%s' for solution '%s': %s".formatted(partInputPath, this.solutionSupplier.get(), e));
            return;
        }

        long result = switch (this.solutionPart) {
            case FIRST -> this.solutionSupplier.get().runPart1(input);
            case SECOND -> this.solutionSupplier.get().runPart2(input);
        };

        IO.println("Result for provided input for part %s of solution '%s' is: %d".formatted(this.solutionPart.getNumberString(), this.solutionSupplier.get(), result));
    }

    private static String getInputDirectoryForSolution(Solution solution) {
        return "inputs/year" + solution.getYear() + "/day" + solution.getDay() + "/";
    }

}
