package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main266A {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(in.readLine());


        String str = in.readLine();

        int count=0;
        for(int i=1;i<str.length();i++)
        {
            char prev = str.charAt(i-1);
            char curr = str.charAt(i);

            if(prev==curr)
            {
                count++;
            }
        }

        System.out.println(count);
    }
}
