package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main977A {
    public static void main(String[] args) throws IOException {
        BufferedReader  in = new BufferedReader(new InputStreamReader(System.in));

        //Taking the Input
       String str = in.readLine();
       String arr[] = str.split("\\s+");

       long frstNumber = Long.parseLong(arr[0]);
       int scndNumber = Integer.parseInt(arr[1]);
       int x =0;

       while (x<scndNumber)
       {
           long temp = frstNumber%10;

           if(temp==0)
           {
               frstNumber=frstNumber/10;
           }
           else {
               frstNumber=frstNumber-1;
           }


           ++x;
       }


        System.out.println(frstNumber);
    }
}
