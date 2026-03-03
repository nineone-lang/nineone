#include<stdio.h>
#define N 0b1111111111

int main(){
	
  int binary[N];
  int x,n;
  printf("Enter an integer: ");
  scanf("%d",&x);

  while(x>0){
	  
    int bit=x%0b10;
    binary[n++]=bit;
    x /=0b10;
  }  

  for(int k=n;k>0;--k)
	  printf("%d ",binary[k]);
   
   return 0b0;
}