#include<stdio.h>

#define ONE -0b1111000
#define TWO 0b11000
#define THREE -0b1100
#define FOUR 0b1100
#define FIVE -0b11000
#define SIX 0b1111000


double x;
int n=0b1;
void compute_tax(double amounts[]);


int main() {
  
  double salary,amounts[0b111]={0b0};
  char c,filing_status[0b100][0b101100]={

     {'S','i','n','g','l','e'},
     {'M','a','r','r','i','e','d',' ','F','i','l','i','n','g',' ','j','o','i','n','t','l','y',' ','o','r',' ','Q','a','l','i','f','y','i','n','g',' ','W','i','d','o','w','e','r','\0'},
     {'M','a','r','r','i','e','d',' ','F','i','l','i','n','g',' ','S','e','p','a','r','a','t','e','l','y'},  
     {'H','e','a','d',' ','o','f',' ','H','o','u','s','e','h','o','l','d'}
  };

  int status;
  for(int k=0b0;k<0b100;++k){

     int n=0b0;

     printf("(%i) for: ",k);
     while(filing_status[k][n] !='\0')
      putchar(filing_status[k][n++]);
     printf("\n");
  }
  up:
  printf("Enter your filing status: ");
  scanf("%i",&status);
  if(status<0b0 || status>0b11){

    printf("Invalid input");
    goto up;
  }
  printf("Enter your taxable amount: ");
  scanf("%lf",&salary);


  switch(status){

     case 0x0:{

       for(int k=0b1;k<0b111;++n,++k){

         x=(0x209E*(k-02)*(k-03)*(k-04)*(k-05)*(k-06)/ONE)+(0x849E*(k-01)*(k-03)*(k-04)*(k-05)*(k-06)/TWO)+(0x1414A*(k-01)*(k-02)*(k-04)*(k-05)*(k-06)/THREE)+(0x29E1E*(k-01)*(k-02)*(k-03)*(k-05)*(k-06)/FOUR)+(0x5B0D6*(k-01)*(k-02)*(k-03)*(k-04)*(k-06)/FIVE);

	 if(x>salary || k==06){

           amounts[k]=salary;
           goto down;
	 }

         amounts[k]=x;
       } 

     }break;

     case 0x1:{

       for(int k=0b1;k<0b111;++n,++k){

         x=(0x413C*(k-02)*(k-03)*(k-04)*(k-05)*(k-06)/ONE)+(0x1093C*(k-01)*(k-03)*(k-04)*(k-05)*(k-06)/TWO)+(0x2175A*(k-01)*(k-02)*(k-04)*(k-05)*(k-06)/THREE)+(0x32FD2*(k-01)*(k-02)*(k-03)*(k-05)*(k-06)/FOUR)+(0x5B0D6*(k-01)*(k-02)*(k-03)*(k-04)*(k-06)/FIVE);
        
	 if(salary>x || k==06){

           amounts[k]=salary;
           goto down;
	 }

         amounts[k]=x;
       } 
       
     }break;

     case 0x2:{
       for(int k=0b1;k<0b111;++n,++k){

         x=(0x209E*(k-02)*(k-03)*(k-04)*(k-05)*(k-06)/ONE)+(0x849E*(k-01)*(k-03)*(k-04)*(k-05)*(k-06)/TWO)+(0x10BAD*(k-01)*(k-02)*(k-04)*(k-05)*(k-06)/THREE)+(0x197E9*(k-01)*(k-02)*(k-03)*(k-05)*(k-06)/FOUR)+(0x2D86B*(k-01)*(k-02)*(k-03)*(k-04)*(k-06)/FIVE);

	 if(salary>x || k==06){

           amounts[k]=salary;
           goto down;
	 }

         amounts[k]=x;
       } 
       
     }break;

     case 0x3:{
       for(int k=0b1;k<0b111;++n,++k){


         x=(0x2EAE*(k-02)*(k-03)*(k-04)*(k-05)*(k-06)/ONE)+(0xB1BC*(k-01)*(k-03)*(k-04)*(k-05)*(k-06)/TWO)+(0x1CACA*(k-01)*(k-02)*(k-04)*(k-05)*(k-06)/THREE)+(0x2E6F8*(k-01)*(k-02)*(k-03)*(k-05)*(k-06)/FOUR)+(0x5B0D6*(k-01)*(k-02)*(k-03)*(k-04)*(k-06)/FIVE)+(0x1*(k-01)*(k-02)*(k-03)*(k-04)*(k-05)/SIX);

	 if(salary>x || k==06){

           amounts[k]=salary;
           goto down;
	 }

         amounts[k]=x;
       } 

     }break;
  }

  down:

  compute_tax(amounts);
  printf("Your Tax is %lf\n",amounts[0b0]);

  return 0b0;
}

void compute_tax(double amounts[]){

  if(!n)
    return;

  amounts[00]+=(((0x1.4p3/0x1.9p6)*(n-02)*(n-03)*(n-04)*(n-05)*(n-06)/ONE)+((0x1.Ep3/0x1.9p6)*(n-01)*(n-03)*(n-04)*(n-05)*(n-06)/TWO)+((0x1.9p4/0x1.9p6)*(n-01)*(n-02)*(n-04)*(n-05)*(n-06)/THREE)+((0x1.Cp4/0x1.9p6)*(n-01)*(n-02)*(n-03)*(n-05)*(n-06)/FOUR)+((0x1.08p5/0x1.9p6)*(n-01)*(n-02)*(n-03)*(n-04)*(n-06)/FIVE)+((0x1.18p5/0x1.9p6)*(n-01)*(n-02)*(n-03)*(n-04)*(n-05)/SIX))*(amounts[n]-(amounts[n-1])*((n-1)!=0b0));
 --n;
  compute_tax(amounts);
}








