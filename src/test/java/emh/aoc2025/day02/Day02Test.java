package emh.aoc2025.day02;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day02Test {

    List<String> input = List.of(
            "11-22",
            "95-115",
            "998-1012",
            "1188511880-1188511890",
            "222220-222224",
            "1698522-1698528",
            "446443-446449",
            "38593856-38593862",
            "565653-565659",
            "824824821-824824827",
            "2121212118-2121212124"
    );

    @Test
    void solve1() {
        assertEquals(1227775554, Day02.solve1(input));
    }

    @Test
    void solve2() {
        assertEquals(4174379265L, Day02.solve2(input));
    }
}
