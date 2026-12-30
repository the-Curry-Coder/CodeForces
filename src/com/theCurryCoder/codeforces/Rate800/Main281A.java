package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main281A {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        String input = in.readLine();
        String res="";

        for(int i=0;i<input.length();i++)
        {
            char ch = input.charAt(i);
            if(i==0)
            {
                res=res.concat(Character.toUpperCase(ch)+"");
            }
            else
            {
                res=res.concat(ch+"");
            }
        }

        System.out.println(res);
    }
}
