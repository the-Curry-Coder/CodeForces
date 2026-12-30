package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main112A {

    public static void main(String[] args) throws IOException {
        BufferedReader read = new BufferedReader(new InputStreamReader(System.in));

        String str1 = read.readLine().toLowerCase();
        String str2= read.readLine().toLowerCase();

        int n = str1.compareTo(str2);

        if(n < 0)
        {
            System.out.println(-1);
        } else if (n==0) {
            System.out.println(0);
        }
        else
        {
            System.out.println(1);
        }


    }
}
