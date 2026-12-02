package io.github.arkosammy12.advent4j;

import picocli.CommandLine;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Supplier;

@CommandLine.Command(
    name = "advent4j",
    mixinStandardHelpOptions = true,
    description = "Run an AoC solution given an input file"
)
public final class Advent4J implements Callable<Integer> {

    @CommandLine.Spec
    private CommandLine.Model.CommandSpec spec;

    @CommandLine.Parameters(
        index = "0",
        arity = "1",
        description = "The year of the AoC problem"
    )
    private int year;

    @CommandLine.Parameters(
        index = "1",
        arity = "1",
        description = "The day of the AoC problem"
    )
    private int day;

    @CommandLine.Parameters(
        index = "2",
        arity = "1",
        description = "The part of the AoC problem"
    )
    private int part;

    @CommandLine.Parameters(
        index = "3",
        arity = "1",
        description = "The path of the input file to use for the solution"
    )
    private Path inputPath;

    @Override
    public Integer call() throws Exception {
        if (this.year < 0) {
            throw new CommandLine.ParameterException(spec.commandLine(), "The AoC year number cannot negative!");
        }
        if (this.day < 0) {
            throw new CommandLine.ParameterException(spec.commandLine(), "The AoC day number cannot negative!");
        }

        if (!Files.exists(this.inputPath)) {
            throw new CommandLine.ParameterException(spec.commandLine(), "The input path '%s' does not exist!".formatted(this.inputPath));
        }

        if (!Files.isRegularFile(this.inputPath)) {
            throw new CommandLine.ParameterException(spec.commandLine(), "The input path '%s' is not a regular file!".formatted(this.inputPath));
        }

        SolutionRegistry solutionRegistry = new SolutionRegistry();

        Optional<Supplier<Solution>> solution = solutionRegistry.getSolution(year, day);
        if (solution.isEmpty()) {
            throw new CommandLine.ParameterException(spec.commandLine(), "No solution found for AoC problem with year number '%d' and day number '%d'!".formatted(this.year, this.day));
        } else {
            long result = switch (part) {
                case 1 -> solution.get().get().runPart1(Files.readString(this.inputPath));
                case 2 -> solution.get().get().runPart2(Files.readString(this.inputPath));
                default -> throw new CommandLine.ParameterException(spec.commandLine(), "The AoC part number must be 1 or 2!");
            };
            IO.println("Result: " + result);
        }

        return 0;
    }

    static void main(String[] args) {
        System.exit(new CommandLine(new Advent4J()).execute(args));
    }

}
