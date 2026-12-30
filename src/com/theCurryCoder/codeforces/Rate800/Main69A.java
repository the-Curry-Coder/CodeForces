package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main69A {

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(in.readLine());
        int i =0 , j =0 , k=0;

        for(int z =1 ;z<=n ;z++)
        {
            String arr[] = in.readLine().split("\\s+");

            i=i+Integer.parseInt(arr[0]);
            j=j+Integer.parseInt(arr[1]);
            k=k+Integer.parseInt(arr[2]);
        }

        if(i == 0 && j == 0 && k ==0)
        {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }

    }
}
