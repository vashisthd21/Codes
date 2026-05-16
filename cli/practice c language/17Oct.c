/* Array continues : Declaration of array , taking input in array , calculation of +ve/-ve elements in array , odd/even 
in a array , a new term(#define max 10 ) is used where #define is used for global values : int or anything else 
is not used in its syntax */
#include<stdio.h>
#define MAX 10
int main(){
    int arr[MAX],elements;
    // Taking input from user for the value of no of elements in array 
    printf("Enter no. of elements you want to store in array \n");
    scanf("%d",&elements);
    // Taking inputs in array by use of 'for' loop 
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);     // integral value of 'i' replace %d in output 
        scanf("%d",&arr[i]);                      /* intput in a loop while i<elements ,if we use (<=) instead of <
         then no of elements exceed because in array index starts from 0 ...
        */
    }
    int n=0,e=0,o=0;                       // n:- no. of negative elements , e:- even , o:- odd
    for(int i=0;i<elements;i++){
        if(arr[i]<0){                          // condition for negative elements
            n++;
        }
        if(arr[i]%2==0){                      // condition for even elements 
            e++;
        }
        if(arr[i]%2!=0){                      // condition for odd elements
            o++;
        }
    }
    // printing the value we calculate in above 'for' loop
    printf("No. of -ve elements is : %d \n",n);
    printf("No. of even elements is : %d \n",e);
    printf("No. of odd elements is : %d \n",o);
    return 0;
}
