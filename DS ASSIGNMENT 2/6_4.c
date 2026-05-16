#include<stdbool.h>
#define max 10
void saddle_point(int matrix[max][max],int row,int col) {
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < col; j++) {
            int key = matrix[i][j];
            bool is_saddle_point = true;  // 1 for true & 0 for false 

            for (int k = 0; k < row; k++) {
                if (key < matrix[k][j]) {
                    is_saddle_point = false;
                    break;
                }
            }

             for (int k = 0; k < col; k++) {
                if (key > matrix[i][k]) {
                    is_saddle_point = false;
                    break;
                }
            }            

            if(is_saddle_point == true){
                printf("Found Saddle point which is at : (%d, %d)\n Value of that saddle point is : %d\n",i,j,key);
                return ;  
            }
        }
    }

    printf("No saddle point found ....:(\n");
}