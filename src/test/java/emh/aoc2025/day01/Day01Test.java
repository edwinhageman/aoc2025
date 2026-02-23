package emh.aoc2025.day01;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day01Test {

    List<String> input = List.of(
            "L68",
            "L30",
            "R48",
            "L5",
            "R60",
            "L55",
            "L1",
            "L99",
            "R14",
            "L82"
    );

    @Test
    void solve1() {
        assertEquals(3, Day01.solve1(input));
    }

    @Test
    void solve2() {
        assertEquals(6, Day01.solve2(input));
    }
}
