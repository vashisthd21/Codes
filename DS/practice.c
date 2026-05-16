// // /*#include<stdio.h>
// // #define size 500
// // int main(){
// //     // int size;
// //     // printf("Enter max size of string:\n");
// //     // scanf("%d",&size);
// //     char str[size];
// //     printf("Enter a string:\n");
// //     gets(str);
// //     int i=0;
// //     while(str[i]!='\0'){
// //         i++;
// //     }
// //     int len=i;
// //     int flag=1,j=0,k=(len-1);
// //      while(j<k){
// //         if(str[j]!=str[k]){
// //             flag = 0;
// //             break;
// //      }
// //      j++,k--;
// //      }
// //     if(flag==1)
// //     printf("Entered string is palindrome.");
// //     else
// //     printf("Entered string is not palindrome.");

// // }*/
// // /*#include<stdio.h>
// // #include<string.h>
// // #define size 500
// // void reverse(char str[],int len){
// //     int i,temp;
// //     for(i=0;i<len/2;i++){
// //         for(int j=len-1-i;j>=0;j--){
// //             temp=str[i];
// //             str[i]=str[j];
// //             str[j]=temp;
// //             break;
// //         }
        
// // }
// // }
// // int main(){
// //     char str[size];
// //     printf("enter a string:\n");
// //     gets(str);
// //     int len=strlen(str);
// //     reverse(str,len);
// //     puts(str);
// //  }*/
// // //  #include<stdio.h>
// // //  typedef struct spterm{
// // //     int row,col,value;
// // //  }spterm;
// // //  void sorting(spterm sparseA[],int n){
// // //     for(int i=1;i<=n;i++){
        
// // //     }
// // //  }
// // //  int main(){

// // //  }
// // //{ Driver Code Starts
// // // Initial Template for C

// // #include <stdio.h>

// // struct pair {
// //     long long int min;
// //     long long int max;
// // };

// // struct pair getMinMax(long long int arr[], long long int n) ;

// // int main() {
// //     long long int t, n, a[100002], i;
// //     struct pair minmax;

// //     scanf("%d", &t);
// //     while (t--) {
// //         scanf("%d", &n);

// //         for (i = 0; i < n; i++) scanf("%d", &a[i]);
// //         minmax = getMinMax(a, n);
// //         printf("%d %d\n", minmax.min, minmax.max);
// //     }
// //     return 0;
// // }
// // // } Driver Code Ends


// // // User function Template for C
// // #include<stdio.h>
// // struct pair {
// //     long long int min;
// //     long long int max;
// // };


// // struct pair getMinMax(long long int arr[], long long int n) {
// //     int min=arr[0],max=arr[0];
// //     for(int i=0;i<n;i++){
// //         if(arr[i]<min){
// //             min = arr[i];
// //         }
// //         if(arr[i]>max){
// //             max = arr[i];
// //         }
// //     }
    
// // }
// // int main(){
// //     long long int t,n,a[100002],i;
// //     struct pair minmax;
// //     scanf("%d",&t);
// //     while(t--){
// //         scanf("%d",&n);
// //         for(i=0;i<n;i++){
// //             scanf("%d",&a[i]);
// //         }
// //         minmax=getMinMax(a,n);
// //         printf("%d %d\n",minmax.min,minmax.max);

// //     }
// //     return 0;
// // }
// #include<stdio.h>
// typedef struct spterm{
//     int row,col,val;
// }spterm;
// void read_matrix(spterm sparse[])
// {
//     for(int i=1;i<=sparse[0].val;i++)
//     {
//         printf("Enter row number of non-zero value:\n");
//         scanf("%d",&sparse[i].row);
//         printf("Enter col number of non-zero value:\n");
//         scanf("%d",&sparse[i].col);
//         printf("Enter non-zero value:\n");
//         scanf("%d",&sparse[i].val);
//     }
// }
// void display(spterm sparse[])
// {   
//     int k=1;
//     for(int i=0;i<sparse[0].row;i++)
//     {
//         for(int j=0;j<sparse[0].col;j++)
//         {
//             if(sparse[k].row==i && sparse[k].col==j)
//             {
//                 printf("%d\t",sparse[k].val);
//                 k++;
//             }
//             else
//             printf("0\t");
//         }
//         printf("\n");
//     }
// }
// void transpose(spterm sparse[] , spterm transp[])
// {   transp[0].col=sparse[0].row;
//     transp[0].row=sparse[0].col;
//     transp[0].val=sparse[0].val;

//     int rowterms[sparse[0].col];
//     int starting_index[sparse[0].col];
//     for(int i=0;i<sparse[0].col;i++)
//     {
//         rowterms[i]=0;
//     }
//     for(int i=1;i<=sparse[0].val;i++)
//     {
//         rowterms[sparse[i].col]++;
//     }
//     starting_index[0]=1;
//     for(int i=1;i<sparse[0].col;i++)
//     {
//         starting_index[i]=starting_index[i-1]+rowterms[i-1];
//     }
//     int col=0,index=0;
//     for(int i=1;i<=sparse[0].val;i++)
//     {   
//         col=sparse[i].col;
//         index=starting_index[col];
//         transp[index].row=sparse[i].col;
//         transp[index].col=sparse[i].row;
//         transp[index].val=sparse[i].val;
//         starting_index[col]++;
//     }
// }
// int main(){
// spterm sparse[101];
// spterm transp[101];
// printf("Enter total number of rows:\n");
// scanf("%d",&sparse[0].row);
// printf("Enter total number of columns:\n");
// scanf("%d",&sparse[0].col);
// printf("Enter total number of non-zero values:\n");
// scanf("%d",&sparse[0].val);
// read_matrix(sparse);
// printf("Original matrix is:\n");
// display(sparse);
// transpose(sparse,transp);
// printf("Transposed matrix is:\n");
// display(transp);
// }
#include<math.h>
#include<stdio.h>
int main(){
    int n = pow(2,192);
    // printf("Enter the number : ");
    // scanf("%d",&n);
    printf("Remainder is : %d",(n) % 2);
}