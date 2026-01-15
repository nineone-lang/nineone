package com.ChapterSeven;
import java.util.Scanner;
import java.util.Arrays;

public class BeanMachine{
  public static void main (String[] args){

    Scanner input = new Scanner(System.in);

    System.out.print("Enter a number of balls to drop: ");
    int balls = input.nextInt();
    System.out.print("Enter the number of balls in the bean Machine: ");
    int slots = input.nextInt();

    machine(slots,balls);
  
  }
  public static void machine(int slots,int balls){

    char[] path = new char[slots-1];
    int[] slot = new int[slots];

    for(int k=0;k<balls;++k){

      path = path(slots);

      int pos = slot(path);
      
      slot[pos] +=1;
      
      for(int i=0;i<path.length;++i)
        System.out.printf("%c",path[i]);
        System.out.print("\n");
    }

    for(int k=balls;k>=1;--k){

      for(int i=0;i<slots;++i){

        if(slot[i]==k){
          System.out.print("0");
          slot[i] -=1;
        }
        else
          System.out.printf(" ");
      }
      System.out.print("\n");
    }
  }

  public static char[] path(int slots){

    char[] path = new char[slots-1];

    for(int k=0;k<slots-1;++k){

      int n = (int)(Math.random()*2);

      if(n==0)
        path[k]='L';

      else
        path[k]='R';
    }

    return path;
  }

  public static int slot (char[] path){

    int count =0;

    for(int k=0;k<path.length;++k){

      if(path[k]=='R')
        ++count;
    }

    return count;
  }
}
