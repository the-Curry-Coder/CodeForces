package com.theCurryCoder.codeforces.Rate800;

import java.util.*;
import java.io.*;

public class Main158A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] a = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }

        int cutoff = a[k - 1]; // k-th place, since arrays start at 0
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] >= cutoff && a[i] > 0) {
                count++;
            }
        }

        System.out.println(count);
    }
}