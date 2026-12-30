/**
 * Problem: Q0.321 - Valid Anagram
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
      String s=sc. nextLine();
      String t=sc. nextLine();
      if(s.length()!=t.length()){
        System. out. println("false");
        return;
    }
      int i=0;
      while(i<s. length()){
        char c=s. charAt(i);
        int j=0;
        while(j<t.length()){
            if(c==t.charAt(j))
              t=t. substring(0,j)+t. substring(j+1);
            j++;
            }
          i++;
          }
        System. out. println(t. length()==0?"true":"false");
}
      }
