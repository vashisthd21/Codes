#include<iostream>
#include<vector>
using namespace std;
bool canPlaceFlowers(vector<int>& flowerbed, int n) {
        // vector<float> countZero;
        // int count = 0;
        // for(int i = 0;i<flowerbed.size();i++){
        //     if(flowerbed[i] == 1 && flowerbed[i+1] == 0){
        //         countZero.push_back(count);
        //         count = 0;
        //     }
        //     else if (flowerbed[i] == 0){
        //         count++;
                
        //     }
        //     else if(flowerbed[i] == 0 && flowerbed[i+1] == 1){
        //         count++;
        //     }
            
        // }
        // countZero.push_back(count);

        // cout<< " Count array is : ";
        // for(int i =0 ;i<countZero.size();i++){
        //     cout<< countZero[i] << " " ;
        // }
        // cout << endl;
        // float maxi = 0;
        // for(int i = 0;i<countZero.size();i++){
        //     countZero[i] = countZero[i]/2;
        //     cout<< countZero[i]<<endl;
        //     if(countZero[i] > maxi ){
        //         maxi = countZero[i];
        //     }
        // }
        // cout<< " Count array is : ";
        // for(int i =0 ;i<countZero.size();i++){
        //     cout<< countZero[i] << " " ;
        // }
        // cout << endl << "Maxi is : ";
        // cout << maxi << endl;
        // if(maxi > float(n)){
        //     return true;
        // }
        // else{
        //     return false;
        // }
    size_t size = flowerbed.size();

    if(flowerbed[0] == 0 && flowerbed[1] == 0){
        n--;
    }
    for(int i = 1;i < size - 1;i++){
        if(flowerbed[i-1] == 0 && flowerbed[i+1] == 0 && flowerbed[i] == 0){
            flowerbed[i] = 1;
            n--;
        }
        else{
            continue;
        }
    }
    if(flowerbed[size-2] == 0 && flowerbed[size - 1] ==0){
        n--;
    }
    if(n<=0){
        return true;
    }
    return false;
    
}
int main(){
    vector<int> p;
    p.push_back(1);
    p.push_back(0);
    p.push_back(0);
    p.push_back(0);
    p.push_back(1);
    p.push_back(0);
    p.push_back(0);

    cout<<canPlaceFlowers(p,2) << endl;
}