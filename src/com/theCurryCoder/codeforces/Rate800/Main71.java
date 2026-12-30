package com.theCurryCoder.codeforces.Rate800;

import java.util.*;
public class Main71 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();

        List<String> list = new ArrayList<>();

        for(int i =0;i<size ; i++)
        {
            String ele = sc.next();
            list.add(ele);
        }

        for(int i =0 ;i< list.size();i++)
        {
            String ele = list.get(i);
            if(ele.length()>10)
            {
                System.out.println(ele.charAt(0)+""+(ele.length()-2)+""+ele.charAt(ele.length()-1));
            }
            else {
                System.out.println(ele);
            }
        }
    }
}
