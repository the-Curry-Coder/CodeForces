package com.theCurryCoder.codeforces.Rate1000;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main118A {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        String str = in.readLine();
        String rs ="";

        char[] arr = str.toCharArray();

        for(char ch :arr)
        {
            if(!(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='O'||ch=='U'||ch=='y'||ch=='Y'||ch=='I'))
            {
                rs = rs+"."+ch;
            }
        }
        System.out.println(rs.toLowerCase());
    }


}



