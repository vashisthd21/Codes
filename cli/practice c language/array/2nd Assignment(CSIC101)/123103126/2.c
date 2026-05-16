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