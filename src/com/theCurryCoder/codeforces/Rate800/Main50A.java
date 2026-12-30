package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main50A {
    public static void main(String[] args) throws IOException {
        BufferedReader read = new BufferedReader(new InputStreamReader(System.in));

        String str = read.readLine();
        String arr[]= str.trim().split("\\s+");

        int len = Integer.parseInt(arr[0]);
        int wid= Integer.parseInt(arr[1]);

        int area = len*wid;

        int out = (int) (area /2.0);

        System.out.println(out);

    }
}
