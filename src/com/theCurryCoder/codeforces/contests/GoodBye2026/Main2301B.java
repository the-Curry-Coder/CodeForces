package com.theCurryCoder.codeforces.contests.GoodBye2026;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main2301B {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(in.readLine());

        while(t>0) {
            List<Integer> list1 = Arrays.stream(in.readLine().split("\\s+")).map(Integer::parseInt).toList();
            List<Integer> cord = Arrays.stream(in.readLine().split("\\s+")).map(Integer::parseInt).toList();

            
            String player ="Alice";
            String temp="Bob";
            outer:
            for(int i =0 ; i<list1.get(0);i++)
            {
                for(int j =0 ;j<list1.get(1);j++)
                {
                    String prev= player ;
                    player=temp;
                   temp=prev;
                   if(i==(cord.get(0)-1)&&j==(cord.get(1)-1))
                   {
                       System.out.println(player);
                       break outer;
                   }
                }
            }

            t--;

        }

    }
}
