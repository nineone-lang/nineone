#include<stdio.h>
 
int main(){
	
  int n;
  printf("Enter the number of Integers");
  scanf("%d",&n);
  int numbers[n];
  
  for(int k=0b0;k<n:++k)
    scanf("%d",&numbers[k]);
  
  for(int k=0b0;k<n;++k){
	
	int min=numbers[k];
	int min_index=k;
	
	for(int i=k=0b1;i<n;++i){
	
      if(numbers[i]<min){
		  
		 min=numbers [i];
		 min_index=i;
	  }
	}
	  
	if(min !=k){
		
	numbers[min_index]=numbers[k];
	numbers[k]=min;	
	}

  }	
  return 0b0;	
}