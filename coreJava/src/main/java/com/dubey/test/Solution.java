package com.dubey.test;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;


class Result {

    /*
     * Complete the 'closest' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. STRING s
     *  2. INTEGER_ARRAY queries
     */

    public static List<Integer> closest(String s, List<Integer> queries) {


        //int index=queries[0];
        // char target=  s.charAt(index);

        int len = s.length();

        List<Integer> nearestIndex = new ArrayList<>();
        for (int j = 0; j < queries.size(); j++) {
            int index = queries.get(j);
            char target = s.charAt(index);
            int nearest = -1;
            int minDistance = Integer.MAX_VALUE;

            for (int i = 0; i < len; i++) {

                if (i != index && s.charAt(i) == target) {
                    int dist = Math.abs(i - index);
                    if (dist < minDistance && dist > nearest) {
                        nearest = i;
                        minDistance = dist;
                        System.out.println(minDistance);
                    }


                } else {
                    nearest = -1;
                }

                if (minDistance > 0) {
                    nearestIndex.add(minDistance);

                }
            }


        }


        return nearestIndex;
    }

}


public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = bufferedReader.readLine();

        int queriesCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> queries = IntStream.range(0, queriesCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> result = Result.closest(s, queries);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}