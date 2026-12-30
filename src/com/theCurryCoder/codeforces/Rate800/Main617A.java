package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main617A {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int frndCord = Integer.parseInt(in.readLine());
        int temp = frndCord;
        int cord=0 , steps =0;
        while(cord!=frndCord)
        {
            if(temp>=5)
            {
                cord+=5;
                temp=temp-5;
                ++steps;
            }
            else if(temp>=4)
            {
                cord+=4;
                temp=temp-4;
                ++steps;
            }
            else if(temp>=3)
            {
                cord+=3;
                temp=temp-3;
                ++steps;
            } else if (temp>=2) {
                cord+=2;
                temp=temp-2;
                ++steps;

            } else if (temp>=1) {
                cord+=1;
                temp=temp-1;
                        ++steps;

            }
        }

        System.out.println(steps);
    }
}
