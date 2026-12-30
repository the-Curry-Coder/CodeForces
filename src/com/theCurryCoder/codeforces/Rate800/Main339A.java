package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main339A {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        String str = in.readLine();


        String arr[] = str.split("\\+");
        int res[]= new int[arr.length];

        for(int i=0;i<arr.length;i++)
        {
            res[i]=Integer.parseInt(arr[i]);

        }
        Arrays.sort(res);

        String result ="";

        for (int re : res) {
            result = result.concat(re + "+");
        }

        System.out.println(result.substring(0,result.length()-1));
    }
}
