package com.ChapterSeven;
import java.util.Scanner;
import java.util.Arrays;

public class Permutations{
  public static void main(String[] args){

    Scanner input = new Scanner(System.in);
    
    int[] numbers = new int[4];

    System.out.print("Enter four integers");

    for(int k=0;k<4;++k)
      numbers[k]=input.nextInt();

    possibilities(numbers);

  }

  public static void possibilities(int[] numbers){

    for(int k=0;k<4;++k){
    
      int temp = numbers[3];
      for(int n=3;n>=1;--n)
        numbers[n]=numbers[n-1];
        numbers[0]=temp;
        
      for(int i=1;i<4;++i){
        
        temp = numbers[3];
        for(int a=3;a>=2;--a)
          numbers[a]=numbers[a-1];
          numbers[1]=temp;

        for(int m=2;m<4;++m){
               
          System.out.print(Arrays.toString(numbers)+"\n");
          temp = numbers[3];
          numbers[3] = numbers[2];
          numbers[2]=temp;
        }
      }
    }

  }
}
