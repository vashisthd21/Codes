#include<stdio.h>
#define max 100
int Queue[max],front[2],rear[2];
void insertq(int val,int i){
    if(i==0){
        if(rear[0] + 1 == rear[1]){       // 
            if(front[i]== -1){
                printf("Queue%d is already full .. \n",(i+1)%2); \
                return ;
            }

            else{
                int j= front[i] + 1;
                int k=0;
                while(j <= rear[i]){
                    Queue[k] = Queue[j];
                    k++;j++;}
                    rear[i] = --k;
                    front[i] = -1;
                }
            
        }
        
            Queue[++rear[i]] = val;
        
    }
    if(i==0){
        if(rear[0] + 1 == rear[1]){       // 
            if(front[i]== -1){
                printf("Queue%d is already full .. \n",(i+1)%2); 
                    // we can use i+1 is place of 1
                return ;
            }

            else{
                int j= front[i] - 1;
                int k=max-1;
                while(j >= rear[i]){
                    k--;j--;
                    Queue[k] = Queue[j];
                }
                    rear[i] = ++k;
                    front[i] = max;
                
            }
        }
        
            Queue[--rear[i]] = val;
    }
}