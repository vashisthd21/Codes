// #include<iostream>
// #include<math.h>
// #include<set>

// using namespace std;
// // int reverse(int num){
// //     int newnum = 0;
// //     while(num>0){
// //         newnum = newnum*10 + num%10;
// //         num = num/10;
// //     }
// //     return newnum;
// // }
// // int reversedigit(int index,int num){
// //     num = num - 6*pow(10,index) + 9*pow(10,index);
// //     return num;
// // }
// // int maximum69Number (int num) {
// //     int newnum = reverse(num);
// //     int index = 0,num1 = newnum;
// //     while(newnum > 0){
// //         if(newnum % 10 != 9){
// //             break;
// //         }
// //         else{
// //             index++;
// //             newnum = newnum / 10;
// //         }
// //     }
// //     newnum = reversedigit(index,num1);
// //     num = reverse(newnum);
// //     return num;
// // }
// int maximum69Number (int num) {
//         string str= to_string(num);
//         int count=str.length();
//         int arr[count];
//         for(int i=0;i<count;i++)
//         {
//             arr[i]=str[i]-'0';
//         }
//         if(count==1 && arr[0]==9)
//         return num;
//         if(arr[0]==6)
//         arr[0]=9;
//         int k=0;
//         while(k<count )
//         {
//             if(arr[k]==6)
//             {
//                 arr[k]=9;
//                 break;
//             }
//             k++;
//         }
//         int number=0;
//         for(int j=0;j<count;j++)
//         {
//             number = number *10 + arr[j];
//         }
//         return number;
//         }
// // int maxDiff(int num) {
        
// //     }
// string removeKdigits(string num, int k) {
//         if(k == num.length()){
//             return "0";
//         }
//         set<char> myset;
//         for(int i =0;i<=k;i++){
//             myset.insert(num[i]);
//         }
//         char minElement = *myset.begin();
//         string result = "";
//         // if(minElement != '0')
//         result.push_back(minElement);
//         for(int i = k+1;i<num.length();i++){
//             result.push_back(num[i]);
//         }
//         int num1 = std::stoi(result);
    
//         string num2 = to_string(num1);
//         return num2;
//     }
// int main(){
//     string num1 = "112";
//     // int p = maximum69Number(num);
//     // cout<< p << endl;
//     cout<< removeKdigits(num1 , 1) <<endl;
// }
#include <iostream>
#include <string>

class Solution {
public:
    int maxDiff(int num) {
        std::string str = std::to_string(num);
        char x = str[0]; // First digit for maximization
        std::string maxStr = str;

        // Replace all occurrences of x with '9' to maximize
        for (char& c : maxStr) {
            if (c == x) {
                c = '9';
            }
        }
        long a = std::stol(maxStr);

        // For minimization, replace all occurrences of x with '1' or '0'
        char y = (x == '1') ? '0' : '1';
        std::string minStr = str;

        // Replace all occurrences of x with y
        for (char& c : minStr) {
            if (c == x) {
                c = y;
            }
        }

        // Ensure minStr does not lead with '0'
        if (minStr[0] == '0') {
            for (char& c : minStr) {
                if (c != '0') {
                    c = '1'; // Change the first non-zero digit to '1'
                    break;
                }
            }
        }

        long b = std::stol(minStr);
        return a - b;
    }
};

int main() {
    Solution solution;
    int num1 = 555;
    int result1 = solution.maxDiff(num1);
    std::cout << "Max difference for 555: " << result1 << std::endl; // Expected Output: 888

    int num2 = 9;
    int result2 = solution.maxDiff(num2);
    std::cout << "Max difference for 9: " << result2 << std::endl; // Expected Output: 8

    return 0;
}
