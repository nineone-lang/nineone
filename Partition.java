package com.ChapterSeven;
import java.util.*;

public class Partition{
  public static void main (String[] args){

    Scanner input = new Scanner(System.in);
    
    System.out.print("Enter list size: ");
    int[] list = new int[input.nextInt()];

    System.out.print("Enter list content");
    for(int k=0;k<list.length;++k)
      list[k]=input.nextInt();

    int n = partition(list);
    System.out.print(Arrays.toString(list));

  }
  public static int partition (int[] list){

   int pivot = list[0];
   int pivotIndex =0;
    int count=0;

    for(int k=1;k<list.length;++k)
      if(list[k]<=pivot)
        ++count;

    pivotIndex = count;
    list[0]=list[count];
    list[count]=pivot;

    for(int k=0;k<pivotIndex;++k){

      if(list[k]>pivot){

        for(int i=++count;i<list.length;++i){

          if(list[i]<=pivot){

            int temp = list[i];
            list[i]=list[k];
            list[k]=temp;
            ++count;
            break;
          }
          ++count;
        }
      }

    }

    return pivotIndex;
  }
}
