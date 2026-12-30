package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main263A {
    public static void main(String[] args) throws IOException {
        BufferedReader read = new BufferedReader(new InputStreamReader(System.in));
        int arr[][] = new int[5][5];
        int res = 0;
        outer:
        for (int i = 0; i < 5; i++) {
            // Read the entire row and split by spaces
            String[] parts = read.readLine().trim().split("\\s+");

            for (int j = 0; j < 5; j++) {
                arr[i][j] = Integer.parseInt(parts[j]);

                if (arr[i][j] == 1) {
                    res = Math.abs(i - 2) + Math.abs(j - 2);
                    System.out.println(res);
                    break outer;
                }
            }
        }
    }
}
