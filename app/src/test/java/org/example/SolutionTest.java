package org.example;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {

    Solution classUnderTest = new Solution();

    @Test
    void spiralOrder_123_456_789() {
        int[][] input = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int[] expected = { 1, 2, 3, 6, 9, 8, 7, 4, 5 };
        List<Integer> result = classUnderTest.spiralOrder(input);
        int[] actual = result
            .stream()
            .mapToInt(i -> i)
            .toArray();

        assertArrayEquals(expected, actual);
    }

    @Test
    void spiralOrder_12_34() {
        int[][] input = { { 1, 2 }, { 3, 4 } };
        int[] expected = { 1, 2, 4, 3 };
        List<Integer> result = classUnderTest.spiralOrder(input);
        int[] actual = result
            .stream()
            .mapToInt(i -> i)
            .toArray();

        assertArrayEquals(expected, actual);
    }

    @Test
    void spiralOrder_1234_5678_9101112() {
        int[][] input = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } };
        int[] expected = { 1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7 };
        List<Integer> result = classUnderTest.spiralOrder(input);
        int[] actual = result
            .stream()
            .mapToInt(i -> i)
            .toArray();

        assertArrayEquals(expected, actual);
    }
}
