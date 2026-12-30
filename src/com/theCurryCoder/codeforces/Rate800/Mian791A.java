package com.theCurryCoder.codeforces.Rate800;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Mian791A {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        String str = in.readLine();

        String strarr[] = str.split("\\s+");

        int arr[] = new int[2];
        arr[0]=Integer.parseInt(strarr[0]);
        arr[1]=Integer.parseInt(strarr[1]);



      int x=0, limak = arr[0] , bob = arr[1];
      while(true)
      {
          x=x+1;
          limak=limak*3;
          bob=bob*2;

          if(limak>bob)
          {
              break;
          }

      }

        System.out.println(x);
    }
}
