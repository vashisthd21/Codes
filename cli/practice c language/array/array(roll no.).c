#include<stdio.h>
 void printing_array(int roll_no[], char name[],int size){
   int i;
   printf("So, the final is given below : \n");
   for(i=0;i<size;i++){
    printf("Roll No: %d  Name:%c\n",roll_no[i],name[i]);
    }

 }
int main(){ 
    int roll_no[100],size;
    char name[100];
    printf("Enter size of roll no. array \n");
    scanf("%d",&size);
     int i;
   for(i=0;i<size;i++){
        // int j=i+1;
        roll_no[i]=i+1;
        printf("Enter name for roll no %d\n",roll_no[i]);
        scanf("%c",&name[i]);
        
    }
    printing_array(roll_no,name,size);
  
    return 0;
}