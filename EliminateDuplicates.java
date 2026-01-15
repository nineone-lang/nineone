package com.ChapterSeven;
import java.util.*;

public class EliminateDuplicates{
  public static void main(String[] args){

    Scanner input = new Scanner(System.in);

    System.out.print("Enter 10 integers");
    int[] numbers = new int[10];

    for(int k=0;k<numbers.length;++k)
      numbers[k] = input.nextInt();

    int[] results = eliminateDuplicates(numbers);

    for(int k=0;k<results.length;++k)
      System.out.print(results[k]+" ");
  }

  public static int[] eliminateDuplicates(int[] numbers){

    int n=numbers[0];
    int[] temp = new int[10];
    int count =0;
    int redundance =0;
    int max=numbers[0];

    for(int k=0;k<numbers.length;++k){
        
        for(int i=0;i<k;++i){

          if(numbers[k]==numbers[i])
            ++redundance;
        }

        if(redundance==0){
          temp[count]=numbers[k];
          ++count;
        }
      redundance=0;   
    }

    int[] distinct = new int[count];

    for(int k=0;k<count;++k)
    distinct[k]=temp[k];

    return distinct;
  }
}
