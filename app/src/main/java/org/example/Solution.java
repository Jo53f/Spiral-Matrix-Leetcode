package org.example;

import java.util.ArrayList;
import java.util.List;

public class Solution {

    public List<Integer> spiralOrder(int[][] matrix) {
        int upper = 1,
            right = matrix[0].length - 1,
            lower = matrix.length - 1,
            left = 0;
        String direction = "right";
        int x = 0,
            y = -1;

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < matrix.length * matrix[0].length; i++) {
            switch (direction) {
                case "right":
                    y++;
                    if (y == right) {
                        direction = "down";
                        right--;
                    }
                    break;
                case "down":
                    x++;
                    if (x == lower) {
                        direction = "left";
                        lower--;
                    }
                    break;
                case "left":
                    y--;
                    if (y == left) {
                        direction = "up";
                        left++;
                    }
                    break;
                case "up":
                    x--;
                    if (x == upper) {
                        direction = "right";
                        upper++;
                    }
                    break;
                default:
                    break;
            }
            result.add(matrix[x][y]);
        }
        return result;
    }
}
