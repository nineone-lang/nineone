package com.ChapterSeven;
import java.util.Arrays;

public class LockerPuzzle{
  public static void main(String[] args){

    boolean[] lockers = new boolean[101];
    

    change(lockers);

    for(int k=1;k<=100;++k)
      if(lockers[k])
      System.out.printf("l%d=%b ",k,lockers[k]);
     
   }

  public static void change(boolean[] lockers){

    for(int k=1;k<=100;++k){

      for(int i=k;i<=100;i+=k){

        lockers[i] = !lockers[i];
      }
    }                             
  }
}
