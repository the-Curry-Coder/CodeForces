package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main110A {

    public static void main(String[] args)throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));


        long temp = Long.parseLong(in.readLine());
        boolean x = true;
        int count = 0;

        while (temp > 0) {
            int rem = (int) temp % 10;
            if (rem == 4 || rem == 7) {

                x = true;
                count = count + 1;
            }

            temp = temp / 10;
        }

        if(count==4 || count==7)
        {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }


    }
}
