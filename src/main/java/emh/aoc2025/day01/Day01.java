package emh.aoc2025.day01;

import emh.aoc2025.common.InputReader;

import java.util.List;

import static java.lang.IO.println;

public class Day01 {

    static int[] parseInput(List<String> input) {
        return input.stream().mapToInt(str -> {
            var i = Integer.parseInt(str.substring(1));
            if ('L' == str.charAt(0)) {
                return i * -1;
            } else {
                return i;
            }
        }).toArray();
    }

    static long solve1(List<String> input) {
        var ints = parseInput(input);
        var result = 0;
        var dial = 50;
        for (int i : ints) {
            dial += i;
            if (dial > 0) {
                dial %= 100;
            }
            if (dial < 0) {
                dial = Math.abs(dial) % 100;
                if (dial != 0) {
                    dial = 100 - dial;
                }
            }
            if (dial == 0) {
                result++;
            }
        }
        return result;
    }

    static long solve2(List<String> input) {
        var ints = parseInput(input);
        var result = 0;
        var dial = 50;
        for (int i : ints) {
            var prevDial = dial;
            dial += i;

            var zeros = 0;

            if (dial > 0) {
                zeros = dial / 100;
                if (prevDial < 0) {
                    zeros++;
                }

                dial %= 100;
            }
            if (dial < 0) {
                dial = Math.abs(dial);

                zeros += dial / 100;
                if (prevDial > 0) {
                    zeros++;
                }

                dial %= 100;
                if (dial != 0) {
                    dial = 100 - dial;
                }
            }
            if (dial == 0 && zeros == 0) {
                result++;
            }
            result += zeros;
        }
        return result;
    }

    void main() {
        var input = InputReader.readLines("day01/input.txt");
        println("Solution 1: " + solve1(input));
        println("Solution 2: " + solve2(input));
    }
}
