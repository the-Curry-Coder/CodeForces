package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main59A {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        String str = in.readLine();

        int uppercase =0;
        int lowercase=0;

        for(int i =0 ;i<str.length();i++)
        {
            char ch = str.charAt(i);

            if(Character.isUpperCase(ch))
            {
                uppercase=uppercase+1;
            }
            if(Character.isLowerCase(ch))
            {
                lowercase=lowercase+1;
            }
        }


         if(uppercase>lowercase)
        {
            System.out.println(str.toUpperCase());
        }
        else {
            System.out.println(str.toLowerCase());
        }

    }
}
