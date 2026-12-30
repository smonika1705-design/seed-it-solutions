/**
 * Problem: Q0.323 - Top K Frequent Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc. nextInt();
      int a[]=new int[n];
      for(int i=0;i<n;i++)
        a[i]=sc. nextInt();
      int k=sc. nextInt();
      for(int x=0;x<k;x++)
        {
          int max=0,num=0;
          for(int i=0;i<n;i++){
            int c=0;
            for(int j=0;j<n;j++)
              if(a[i]==a[j]&&a[i]!=-999)
                c++;
            if(c> max){
              max=c;
              num=a[i];
              }
            }
          System. out. print(num+" ");
          for(int i=0;i<n;i++)
            if(a[i]==num)
              a[i]=-999;
          }
    }
}
