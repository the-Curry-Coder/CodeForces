package com.theCurryCoder.codeforces.Rate800;

import java.util.Scanner;

public class Main282A {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int cnt =0;
        while(size>0)
        {
            String ele = sc.next();
            if("++X".equalsIgnoreCase(ele))
            {
                ++cnt;
            }
            else if("X++".equalsIgnoreCase(ele))
            {
                cnt++;
            }
            else if("--X".equalsIgnoreCase(ele))
            {
                --cnt;
            }
            else {
                cnt--;
            }

            size--;
        }

        System.out.println(cnt);

    }
}
