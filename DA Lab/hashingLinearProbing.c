#include<stdio.h>
#include<stdlib.h>
#define SIZE 10
void init(int arr[]){
    for(int i=0;i<SIZE;i++){
        arr[i] = -1;
    }
}
int hashFunc(int key){
    return key % SIZE;
}
void insertVal(int arr[],int key){
    int val = hashFunc(key);
    if(arr[val] == -1){
        arr[val] = key;
    }
    else{
        printf("Collision occurs for value %d\n",key);
        int i = 1;
        while(arr[val] != -1){
            val += i;
        }
        arr[val] = key;
    }
}
void print(int arr[]){
    for(int i=0;i<SIZE;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int arr[SIZE];
    init(arr);
    insertVal(arr,10);
    insertVal(arr,20);
    insertVal(arr,11);
    insertVal(arr,36);
    insertVal(arr,24);
    insertVal(arr,77);
    insertVal(arr,98);
    insertVal(arr,29);
    insertVal(arr,13);
    insertVal(arr,12);
    insertVal(arr,22);
    printf("Stored value is : ");
    print(arr);
}