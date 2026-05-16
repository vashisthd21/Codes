#include<stdio.h>
#define max 100
int queue[max],front[2],rear[2];
void insertq(int value,int i){
    if(i==0){
        if(rear[0]+1 == rear[1]){
            if(front[i]==(-1)){
                printf("Queue %d is overflow \n",(i+1)%2);
                return ;
            }
            else{
                int j = front[i]+1;
                int k = 0;
                while(j <= rear[i]){
                    queue[k] = queue[j];
                    k++,j++;
                }
                front[i] = -1;
                k--;
                rear[i] = k;
            }
        }
        rear[i]++;
        queue[rear[i]] = value;
    }

    if(i==1){
        if(rear[0] + 1 == rear[1]){
            if(front[i]==max){
                printf("Queue %s is overflow \n",(i+1)%2);
                return ;
            }
            else{
            int j = front[i] - 1;
            int k = max - 1;
            while(j >= rear[i]){
                k--,j--;
                queue[k] = queue[j];
            }
            front[i] = max;
            k++;
            rear[i] = k;

            }
        }
        rear[i]--;
        queue[rear[i]] = value;
    }
}