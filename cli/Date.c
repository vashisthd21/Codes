#include<stdio.h>
 void printing_array(int roll_no[], char name[]){
     printf("Roll No: %d\nName:%s",roll_no,name);
 }
int main(){
    int roll_no[100],size,i;
    char name[100];
    printf("Enter size of roll no. array \n");
    scanf("%d",&size);
    for(i=0;i<size;i++){
        int j=i+1;
        roll_no[i]=j;
        printf("Enter name for roll no %d\n",roll_no[i]);
        scanf("%s",&name);
//          printf("Roll No: %d\nName:%s",roll_no,name);
    }
     printing_array(roll_no,name);
    return 0;
}
