#include<stdio.h>
int duplicateInArray(int arr[], int size){
    int c[size];
    int d=0;
    for(int i=0;i<size;i++){
        for(int j=i+1;j<size;j++){
        if(arr[i]==arr[j]){
            c[d++]=arr[j];
        }
        }
    }
    printf("Total number of duplicate elements found in the array is : %d\n",+d);
    printf("Duplicate elements : ");
    for(int i=0;i<+d;i++)
    printf("%d  ",c[i]);
    return 0;

}
int main(){
    int size;
    printf("Enter the size of array \n");
    scanf("%d",&size);
    int arr[size];
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    duplicateInArray(arr,size);
}
