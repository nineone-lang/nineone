package com.ChapterSeven;
import java.util.*;

public class Hangman{
  public static void main (String[] args){
    
    Scanner input = new Scanner(System.in);

    char c ='0';

    String[] s = {"program","scanner","loop","iteration","While","for","java"};
    do{

     int n = (int)(Math.random()*s.length);

     displayGame(s[n]);

      System.out.print("Do you want to guess another word? Enter Y/N: ");
      c = input.next().toLowerCase().charAt(0);
    }while(c == 'y');

  }
  public static void displayGame(String s){

    Scanner input = new Scanner(System.in);

    int n = s.length();
    int miss =0;
    char[] word = new char[n];
    char[] fill = new char[n];
    char[] letters = new char[26];
    char c = '\u0000';
    Arrays.fill(fill,'*');

    for(int k=0;k<n;++k)
      word[k]=s.charAt(k);

    while(!(allMatched(fill))){

      System.out.print("Enter a letter in word ");
      for(int k=0;k<n;++k)
        System.out.printf("%c",fill[k]);
        System.out.print("> ");
        c = input.next().toLowerCase().charAt(0);


        if(isRedundant(letters,c)){
          System.out.printf("%c is already chosen\n",c);
          continue;
        }

        if(isInWord(word,c)){

          for(int k=0;k<n;++k)
            if(c==word[k])
              fill[k]=word[k];
              
          continue;
        }
        
        System.out.printf("%c is not in the word\n",c);
        ++miss;
      }
      System.out.printf("the word is %s. You missed %d times\n",s,miss);
  }

  public static boolean isRedundant(char[] letters,char c){

    for(int k=0;k<26;++k)
      if(c == letters[k])
        return true;

    for(int k=0;k<26;++k){
      if(letters[k]=='\u0000'){
        letters[k]=c;
        break;
      }
    }

    return false;
  }

  public static boolean isInWord(char[] word,char c){

    for(int k=0;k<word.length;++k)
      if(word[k]==c)
        return true;
      
    return false;
  }

  public static boolean allMatched(char[] fill){

    for(int k=0;k<fill.length;++k)
      if(fill[k]=='*')
        return false;

    return true;
  }
}
