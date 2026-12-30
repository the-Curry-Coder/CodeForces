package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Main236A {

    public static void main(String[] args)  throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        String str = in.readLine();
        Set<Character> set = new HashSet<>();
        for(int i =0 ;i<str.length();i++)
        {
            char ch = str.charAt(i);
            set.add(ch);
        }
        if(set.size()%2!=0)
        {
            System.out.println("IGNORE HIM!");
        }
        else {
            System.out.println("CHAT WITH HER!");
        }

    }
}
