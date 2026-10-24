package com.practice.dsa.stream.advanced;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

public class FindDuplicates_newArray {
    //EPAM interview question
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 20, 40, 10);

        Set<Integer> seen = new HashSet<>();

        List<int[]> result = IntStream.range(0, list.size())
                .filter(p -> !seen.add(list.get(p)))
                .mapToObj(i -> new int[]{i, list.get(i)})
                .toList();

        result.forEach(arr ->
                System.out.println("Index: " + arr[0] + ", Value: " + arr[1]));

    }
}
