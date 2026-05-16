#include<stdio.h>
#include<stdbool.h>
int direction[4][2] = {{1, 1},{1, -1},{-1, 1},{-1, -1}};
void solve(int mat[100][100], int n, int m) {
    for (int i= 0; i < n; i++) {
        for (int j=0;j <m;j++) {

            bool greater = false,smaller = false,equal = false;
            for (int k = 0; k < 4; k++) {
                if (i + direction[k][0] >= 0 && i + direction[k][0] < n && j + direction[k][1] >= 0 && j + direction[k][1] < m) {
                    int x= i+direction[k][0];
                    int y= j+ direction[k][1];
                    if(mat[x][y] <mat[i][j]) {
                        greater = true;
                    } 
                    else if(mat[x][y]== mat[i][j]) {
                        equal= true;
                    } 
                    else{
                        smaller= true;
                    }
                }
            }

            if((greater&&smaller) || equal) {
                printf("e ");
            } 
            else if(greater) {
                printf("g ");
            } 
            else{
                printf("s ");
            }
        }
        printf("\n");
    }
    return ;
}

int main() {
    int n, m;
    printf("Enter rows and columns: ");
    scanf("%d %d",&n,&m);

    int mat[100][100];

    printf("Enter matrix: \n");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            scanf("%d", &mat[i][j]);
        }
    }

    solve(mat, n, m);

    return 0;
}