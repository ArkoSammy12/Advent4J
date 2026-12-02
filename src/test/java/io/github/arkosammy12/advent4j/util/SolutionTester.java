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

    public SolutionTester(Supplier<Solution> solutionSupplier) {
        this.solutionSupplier = solutionSupplier;
    }

    public void runPart1(String input, long expectedResult) {
        Solution solution = this.solutionSupplier.get();
        long actualResult = solution.runPart1(input);
        assertEquals(expectedResult, actualResult, () -> "Expected '%d' for sample result of part 01 of solution '%s', but was '%d'".formatted(expectedResult, solution, actualResult));
    }

    public void runPart2(String input, long expectedResult) {
        Solution solution = this.solutionSupplier.get();
        long actualResult = solution.runPart2(input);
        assertEquals(expectedResult, actualResult, () -> "Expected '%d' for sample result of part 02 of solution '%s', but was '%d'".formatted(expectedResult, solution, actualResult));
    }

    public void runInput(SolutionPart solutionPart) {
        Solution solution = this.solutionSupplier.get();
        
        URL inputDirectoryUrl = this.getClass().getClassLoader().getResource(getInputDirectoryForSolution(solution));
        assumeFalse(inputDirectoryUrl == null, () -> "Could not find input directory for solution '%s'".formatted(solution));

        Path inputDirectoryPath;
        try {
            inputDirectoryPath = Paths.get(inputDirectoryUrl.toURI());
        } catch (URISyntaxException e) {
            abort("Could not get input directory path for solution '%s': %s".formatted(solution, e));
            return;
        }

        assumeTrue(Files.exists(inputDirectoryPath), () -> "The input directory path %s for solution '%s' does not exist!".formatted(inputDirectoryPath, solution));
        assumeTrue(Files.isDirectory(inputDirectoryPath), () -> "The input path %s for solution '%s' is not a directory!".formatted(inputDirectoryPath, solution));

        Path partInputPath = inputDirectoryPath.resolve(solutionPart.getInputFileName());
        assumeTrue(Files.exists(partInputPath), () -> "Could not find '%s' for solution '%s'!".formatted(solutionPart.getInputFileName(), solution));
        assumeTrue(Files.isRegularFile(partInputPath), () -> "The '%s' for solution '%s' is not a regular file!".formatted(solutionPart.getInputFileName(), solution));

        String input;
        try {
            input = Files.readString(partInputPath);
        } catch (IOException e) {
            abort("Failed to read input from '%s' for solution '%s': %s".formatted(partInputPath, solution, e));
            return;
        }

        long result = switch (solutionPart) {
            case FIRST -> solution.runPart1(input);
            case SECOND -> solution.runPart2(input);
        };

        IO.println("Result for provided input for part %s of solution '%s' is: %d".formatted(solutionPart.getNumberString(), solution, result));
    }

    private static String getInputDirectoryForSolution(Solution solution) {
        return "inputs/year" + solution.getYear() + "/day" + solution.getDay() + "/";
    }

}
