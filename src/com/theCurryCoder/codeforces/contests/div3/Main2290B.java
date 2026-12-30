package com.theCurryCoder.codeforces.contests.div3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main2290B {

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(in.readLine());
        int count = 0;
        StringBuilder res = new StringBuilder();
        //This is the Intilal Commit 

        for (int i = 0; i < n; i++) {
            count = 0;
            int x = Integer.parseInt(in.readLine());
            String str = in.readLine();

            if (str.charAt(0) != 'R') {
                count = count + 1;

            }


            for (int y = 1; y < str.length(); y++) {
                if (!((str.charAt(y - 1) == 'B' && str.charAt(y) == 'R') || (str.charAt(y - 1) == 'R' && str.charAt(y) == 'B'))) {
                    count = count + 1;


                }
            }
            res.append(count).append('\n');


        }
        System.out.print(res);


    }
}
