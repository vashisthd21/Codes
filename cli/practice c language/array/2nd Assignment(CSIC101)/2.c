#include<stdio.h>
void sum_of_array(int arr[], int n)
{
    int sum=0;
    for(int i=0;i<n;i++)
    {
        sum+=arr[i];
    }
    printf("Sum of array is:%d\n",sum);
}

void multiply_by_three(int arr[], int n)
{
    printf("Array after multiplication by 3 is:\n");
    for(int i=0;i<n;i++)
    {
        arr[i]=3*arr[i];
        printf("%d ",arr[i]);
    }
    printf("\n");
}

void print_tables(int n)
{
    printf("Tables in tabular form:\n");
    for(int i=1;i<=n;i++)
    {
        for(int j=1;j<=n;j++)
        {
            printf("%d * %d = %d\n",i,j,i*j);
        }
        printf("\n");
    }
}
void print_array(int arr[], int n)
{ 
    printf("Array is:\n");
    for(int i=0;i<n;i++)
    {
        printf("%d ",arr[i]);
    }
        printf("\n");
}
    int main(){
    int n;
    printf("Enter size of array:\n");
    scanf("%d",&n);
    int arr[n];
    for(int i=0;i<n;i++)
    {
        printf("Enter element of arr[%d]:\n",i);
        scanf("%d",&arr[i]);
    }
        print_array(arr,n);
        sum_of_array(arr,n);
        multiply_by_three(arr,n);
        print_tables(n);
return 0;
}
// #include<stdio.h>
// #define size 10
// int sum_of_elements(int arr[]){
//     int sum=0;
//     for(int i=0;i<size;i++){
//         sum+=arr[i];
//     }
//     return sum;
// }
// void multiply_by_3(int arr[]){
//     for(int i=0;i<size;i++){
//         arr[i]=3*arr[i];
//     }
// }
// void printArray(int arr[]){
//     printf("Array after performing above operation \n");
//     printf("Position of Element\t Value of Element\n");
//     for(int i=0;i<size;i++){
//         printf("%d \t\t\t %d\n",i+1,arr[i]);
//     }
// }
// int main(){
//     int arr[size];
//     for(int i=0;i<size;i++){
//         printf("Enter value of arr[%d]:\n",i);
//         scanf("%d",&arr[i]);
//     }
//     // Adding all elements of array 
//     printf("Sum of all elements of array is : %d\n",sum_of_elements(arr));
//     // Multiplying all elements with 3
//     multiply_by_3(arr);
//     printArray(arr);
// }