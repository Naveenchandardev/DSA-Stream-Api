package com.practice.dsa.stream.advanced;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Reverse_sort {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 12, 25, 15, 30, 100, 45);

        List<Integer> output = list.stream().filter(
                a->String.valueOf(a).startsWith("1")
        ).sorted(Comparator.reverseOrder()).toList();
        System.out.println(output);
    }
}
