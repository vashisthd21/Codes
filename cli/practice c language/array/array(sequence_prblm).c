#include<stdio.h>
void first_difference(int arr[],int size){
int a[100];
for(int i=0;i<size;i++){
    a[i]=arr[i+1]-arr[i];

}
printf("The first difference array is : ");
for (int i=0;i<size-1;i++){
    printf("%d ",a[i]);
}
printf("\n");
}
void second_difference(int arr[],int size){
int a[100];
for(int i=0;i<size;i++){
    a[i]=arr[i+1]-arr[i];

}
int b[100];
for (int i=0;i<size;i++){
    b[i]=a[i+1]-a[i];
}
printf("The second difference array is : ");
for (int i=0;i<size-2;i++){
    printf("%d ",b[i]);
}
printf("\n");
}
void third_difference(int arr[],int size){
int a[100];
for(int i=0;i<size;i++){
    a[i]=arr[i+1]-arr[i];
}
int b[100];
for (int i=0;i<size;i++){
    b[i]=a[i+1]-a[i];
}
int c[100];
for(int i=0;i<size;i++){
    c[i]=b[i+1]-b[i];
}
printf("The third difference array is : ");
for (int i=0;i<size-3;i++){
    printf("%d ",c[i]);
}
printf("\n");
}
int main(){
     int arr[100],size;
     printf("Enter the size of array \n");
    scanf("%d",&size);
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    first_difference(arr,size);
    second_difference(arr,size);
    third_difference(arr,size);
}