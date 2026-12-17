//1. Count message characters

import java.util.*;
public class Main {
    public static void main(String[] args) {
      String s="Meet me at 8!";
      int lcount=0;
      int dcount=0;
      int wcount=0;
      int count=0;
      for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch==' '){
          wcount++;
        }
        else if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')){
          lcount++;
        }
        else if(ch>='0' && ch<='9'){
          dcount++;          
        }
        else{
          count++;          
        }        
      }
      System.out.println("Letter: "+lcount);
        System.out.println("digit: "+ dcount);
        System.out.println("whitespace: "+wcount);
        System.out.println("punctuation: "+count);
    }
}

//2. Normalize spaces

import java.util.*;
public class Main {
    public static void main(String[] args) {
      String s="  Hello   team!   Meet   at 5  ";
      s=s.trim().replaceAll("\\s+"," ");
      System.out.println(s);
    }
}

//3. Find a substring in a message

import java.util.*;
public class Main {
    public static void main(String[] args) {
      String message="Please send the report today";
      String search="report";
      if(message.contains(search)){
        System.out.println(message.indexOf(search)+1);
      }
      else{
        System.out.print(-1);
      }
    }
}
//4. Find the first non-repeating character
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (s.indexOf(ch) == s.lastIndexOf(ch)) {
                System.out.println(ch);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No non-repeating character");
        }
    }
}
//6. Check for a palindrome phrase

import java.util.*;
public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String s=sc.nextLine();
      s=s.trim().replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        int left=0;
        int right=s.length()-1;
        
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                  System.out.println("Not a Palindrome");
                  
            }
            left++;
            right--;
        }
        System.out.println("Palindrome");
    }
}
