package com.ChapterSeven;
import java.util.Arrays;

public class Dice{
  public static void main (String[] args){

    int[] d1 = {1,2,3,4,5,6};
    int[] d2 = {1,2,3,4,5,6};
    int[] d3 = {1,2,3,4,5,6};

    possibilities(d1,d2,d3);
  }

  public static void possibilities(int[] d1,int[] d2,int[] d3){

    int count =0;

    for(int k=0;k<6;++k){

      int temp = d1[5];
      for(int q=5;q>0;--q)
        d1[q]=d1[q-1];
      d1[0]=temp;

      for(int i=0;i<6;++i){

        temp=d2[5];
        for(int q=5;q>0;--q)
          d2[q]=d2[q-1];
        d2[0]=temp;

        for(int m=0;m<6;++m){

           temp = d3[5];
           for(int q=5;q>0;--q)
             d3[q]=d3[q-1];
           d3[0]=temp;          

          if((d1[0]+d2[0]+d3[0])==9){
              System.out.printf(" %d %d %d\n",d1[0],d2[0],d3[0]);
              ++count;
          } 
        }
      }
    }

    System.out.printf("There are %d possibilities",count);
  }
}
