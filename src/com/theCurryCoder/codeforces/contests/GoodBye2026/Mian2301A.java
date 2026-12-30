package com.theCurryCoder.codeforces.contests.GoodBye2026;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

public class Mian2301A {

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(in.readLine());
        int count =0;

        while (t>0)
        {
            int x = Integer.parseInt(in.readLine());
           List<Integer> list =  Arrays.stream(in.readLine().split("\\s+")).map(Integer::parseInt).toList();
            count=0;
            int arr[] = new int[list.size()];
            Arrays.fill(arr,0);
           for(int i =0; i<list.size();i++)
           {
               for(int j=i;j<list.size();j++)
               {

                   int ele = list.get(i)+list.get(j);

                   for(int y =0 ;y<list.size();y++)
                   {
                       if(ele==list.get(y) && arr[y]!=1)
                       {

                           arr[y]=1;
                          count++;
                       }
                   }

               }

           }
            t--;
            System.out.println(count);
        }
    }
}
