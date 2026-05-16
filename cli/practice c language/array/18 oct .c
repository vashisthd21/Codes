// #include<stdio.h>
// int main(){
//     // int size;
//     // int arr[100];
//     // int sum_even =0,sum_odd=0;
//     // printf("Enter the size of array \n");
//     // scanf("%d",&size);
//     // for(int i=0;i<size;i++){
//     //     printf("Enter the value of arr[%d]\n",i);
//     //     scanf("%d",&arr[i]);
//     // }
//     // for(int i=0;i<size;i+=2){
//     //  sum_odd = sum_odd + arr[i];
//     //  sum_even =  sum_even+arr[i+1];
//     // }
//     // printf("Sum of values at odd places is : %d \n",sum_odd);
//     // printf("Sum of values at even places is : %d \n",sum_even);
//     // return 0;
//     printf("Enter the sizzze of the array");
//     int n;
//     scanf("%d",&n);
//     //char carry[n];
//     int arr[n];
//     int max=0;
//     int min=9;
//    // float farray[n];
//     for(int i=0;i<n;i++){
//         printf("Enter the value of arr[%d]\n",i);
//         scanf("%d",&arr[i]);
//     }
//  for(int i=0;i<n;i++){
// if(arr[i]>max){
//     max=arr[i];
// }
// else if(arr[i]<min){
//     min=arr[i];

// }
// }
// printf("The max value is %d",max);
// printf("The min value is %d",min);
//     }
// program of getting about a specific value at any index of array 
/*#include<stdio.h>
int main(){
    int arr[20],elements;
    printf("Enter the no of elements you want to store in array \n");
    scanf("%d",&elements);
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    int index;
    printf("Enter value of index of which u want to get info \n");
    scanf("%d",&index);

    printf("Value of arr[%d] is %u\n",index,arr[index]);
    printf("Adress of arr[%d] is [%u]\n",index,&arr[index]);
}*/
/*  program to find the size of datatype and memory allocated to the different arrays 
#include<stdio.h>
int main(){
    int i[10];
    char c[10];
    long l[10];
    printf("The type 'int' reuires %d bytes \n",sizeof(int));
    printf("The type 'char' reuires %d bytes \n",sizeof(char));
    printf("The type 'long' reuires %d bytes \n",sizeof(long));
    printf("%d memory allocated to array i[10]\n",sizeof(i));
    printf("%d memory allocated to array c[10]\n",sizeof(c));
    printf("%d memory allocated to array l[10]\n",sizeof(l));
    return 0;
}*/
/* Print elements and their address 
#include<stdio.h>
int main(){
    char name[5] = {'A','R','R','A','Y'};
    printf("Character\t\t Memory Location \n");
    for(int i=0;i<5;i++){
        printf("   [%c]\t\t            [%u]\n",name[i],&name[i]);
    }
}*/
/*#include<stdio.h>
int sum_at_even(int arr[],int elements){
    int sum=0;

    for(int i=0;i<elements;i++){
        if(i%2==1)
        sum+=arr[i];
    }
    return sum;
}
int product_at_odd(int arr[],int elements){
    int product = 1;

    for(int i=0;i<elements;i++){
        if(i%2==0)
        product*=arr[i];
    }
    return product;
}
int main (){
    int arr[10],elements;
    printf("Enter the no of elements you want to store in array \n");
    scanf("%d",&elements);
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printf("Sum of elements at even places : %d\n",sum_at_even(arr,elements));
    printf("Product of elements at odd places : %d\n",product_at_odd(arr,elements));
}*/
/*#include<stdio.h>
int main(){
    static char s[15];
    int i,c=0;
    char f;
    puts("Enter a String : ");
    gets(s);
    puts("Enter a Character to Find : ");
    f= getchar();
    for(i=0;i<15;i++){
        if(s[i]==f)
        c++;
    }
    printf("The Character (%c) in a String (%s) occurs %d times.",f,s,c);
}*/
// Addition of two arrays 
/*#include<stdio.h>
void sum_of_two_arrays(int arr1[],int arr2[],int elements){
int sumArray[100];
for(int i=0;i<elements;i++){
    sumArray[i] = arr1[i] + arr2[i];
}
printing_array(sumArray,elements);
}
void printing_array(int arr[],int size){
    printf("The sum array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
int arr1[100],arr2[100],elements;
printf("Enter number of elements u want to store in array \n");
scanf("%d",&elements);

for(int i=0;i<elements;i++){
        printf("Enter the value of arr1[%d]\n",i);
        scanf("%d",&arr1[i]);
    }
    for(int j=0;j<elements;j++){
        printf("Enter the value of arr2[%d]\n",j);
        scanf("%d",&arr2[j]);
    }
    sum_of_two_arrays(arr1,arr2,elements);
}*/
// Product of two Arrays 
/*#include<stdio.h>
void product_of_two_arrays(int arr1[],int arr2[],int elements){
int productArray[100];
for(int i=0;i<elements;i++){
    productArray[i] = arr1[i] * arr2[i];
}
printing_array(productArray,elements);
}
void printing_array(int arr[],int size){
    printf("The sum array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
int arr1[100],arr2[100],elements;
printf("Enter number of elements u want to store in array \n");
scanf("%d",&elements);

for(int i=0;i<elements;i++){
        printf("Enter the value of arr1[%d]\n",i);
        scanf("%d",&arr1[i]);
    }
    for(int j=0;j<elements;j++){
        printf("Enter the value of arr2[%d]\n",j);
        scanf("%d",&arr2[j]);
    }
    product_of_two_arrays(arr1,arr2,elements);
}*/
// code for sorting (some error)
/*#include<stdio.h>
void printArray(int array[],int elements){
    printf("\nArray is : ");
    for (int i=0;i<elements;i++){
        printf("%d ",array[i]);
    }
}
void sortArray(int array[],int elements){
    for(int i=0;i<elements;i++){
        if(array[i]>array[i+1]){
            int c= array[i+1];
            array[i+1] = array [i];
            array[i] =c;
        }
        else
        return;
    }
}
int main(){
    int array[20],elements;
    printf("Enter number of elements u want to store in array \n");
    scanf("%d",&elements);
    // taking input from user 
    for(int i=0;i<elements;i++){
        printf("Enter the value of arr1[%d]\n",i);
        scanf("%d",&array[i]);
    }
    printArray(array,elements);
    sortArray(array,elements);
    printArray(array,elements);
}*/
#include<stdio.h>
void printArray(int array[],int elements){
    printf("\nArray is : ");
    for (int i=0;i<elements;i++){
        printf("%d ",array[i]);
    }
}
void sorting(int array[],int elements){
    while (elements>0){
    int max=array[0];
    for(int i=0;i<elements;i++){
        for(int j=0;j<elements;j++){
        if(array[j]>max){
            max = array[j];
        }
        array[elements]= max;
    }

    printf("%d\n",max);
    //  array[elements] = max;
    elements--;
    }
   
}
}
int main(){
    int array[20],elements;
    printf("Enter number of elements u want to store in array \n");
    scanf("%d",&elements);
    // taking input from user 
    for(int i=0;i<elements;i++){
        printf("Enter the value of arr1[%d]\n",i);
        scanf("%d",&array[i]);
    }
    sorting(array,elements);
    printArray(array,elements);
}