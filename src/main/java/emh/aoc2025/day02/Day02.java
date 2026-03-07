package emh.aoc2025.day02;

import emh.aoc2025.common.InputReader;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.LongStream;
import java.util.stream.Stream;

import static java.lang.IO.println;

public class Day02 {

    static List<String> parseInput(List<String> input) {
        return input.stream().map(line -> line.split(",")).flatMap(Arrays::stream).toList();
    }

    static boolean isValidId1(String val) {
        if (val.length() % 2 != 0) {
            return false;
        }
        var mid = val.length() / 2;
        var first = val.substring(0, mid);
        return first.concat(first).equals(val);
    }

    static boolean isValidId2(String val) {
        int n = val.length();
        int mid = n / 2;

        for (int i = 1; i <= mid; i++) {
            if (n % i != 0) {
                continue;
            }

            int parts = n / i;
            if (parts < 2) {
                continue;
            }

            var part = val.substring(0, i);
            boolean matches = true;

            for (int j = i; j < n; j += i) {
                if (!val.regionMatches(j, part, 0, i)) {
                    matches = false;
                    break;
                }
            }

            if (matches) {
                return true;
            }
        }
        return false;
    }

    static Stream<String> generateRange(String rangeDefinition) {
        var range = rangeDefinition.split("-");
        return LongStream.rangeClosed(Long.parseLong(range[0]), Long.parseLong(range[1])).mapToObj(Long::toString);
    }

    static long solve(List<String> input, Predicate<String> validId) {
        return parseInput(input)
                .stream()
                .flatMap(Day02::generateRange)
                .filter(validId)
                .mapToLong(Long::parseLong)
                .sum();
    }

    static long solve1(List<String> input) {
        return solve(input, Day02::isValidId1);
    }

    static long solve2(List<String> input) {
        return solve(input, Day02::isValidId2);
    }

    void main() {
        var input = InputReader.readLines("day02/input.txt");
        println("Solution 1: " + solve1(input));
        println("Solution 2: " + solve2(input));
    }
}
