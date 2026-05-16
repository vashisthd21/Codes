// // #include<iostream>
// // using namespace std;
// // int main(){

// // }
// void setup(){
//     pinMode(3, OUTPUT);
//     pinMode(5, OUTPUT);
//     pinMode(7, OUTPUT);
//     Serial.begin(9600);
// }
// void loop() {
//     int sensorValue = analogRead(A0);
//     float voltage = sensorValue * (5.0 / 1023.0);
//     float temperatureCelsius = voltage * 100;
//     Serial.print("Temperatur: ");
//     Serial.print(temperatureCelsius);
//     Serial.println("\xB0 C");
//     if(temperatureCelsius >= 45){
//         digitalWrite(3, HIGH);
//         digitalWrite(5, HIGH);
//         digitalWrite(7, HIGH);
//     }
//     else if (temperatureCelsius >= 35 && temperatureCelsius < 45){
//         digitalWrite(3, HIGH);
//         digitalWrite(5, HIGH);
//         digitalWrite(7, LOW);
//     }
//     else if(temperatureCelsius >= 30 && temperatureCelsius < 35){
//         digitalWrite(3, HIGH);
//         digitalWrite(5, LOW);
//         digitalWrite(7, LOW);
//     }
//     else{
//         digitalWrite(3, LOW);
//         digitalWrite(5, LOW);
//         digitalWrite(7, LOW);
//     }
//     delay(1000);
// }
#include<iostream>
#include<vector>
using namespace std;
// bool canThreePartsEqualSum(vector<int>& arr){
//     size_t size = arr.size();
//     int sum = 0,j;
//     for(int i =0;i<size - 1;i++){
//         sum += arr[i];
//         j = size - 1;
//         int newsum = 0;
//         while(j>i){
//             newsum += arr[j];
//             if(newsum > sum){
//                 break;
//             }
//             if(newsum == sum){
//                 int thirdSum = 0;
//                 for(int k = i+1;k<j;k++){
//                     thirdSum += arr[k];
//                 }
//                 if(thirdSum == sum){
//                     return true;
//                 }
//             }
//             j--;
//         }
//     }
//     return false;
// }
bool canThreePartsEqualSum(vector<int>& arr) {
        int totalSum = 0;

        // Calculate the sum of all elements in the array
        for (int value : arr) {
            totalSum += value;
        }

        // If the total sum is not divisible by 3, we can't partition it into three parts with equal sum
        if (totalSum % 3 != 0) return false;

        // The target sum for each of the three parts
        int targetSum = totalSum / 3;
      
        // Indices to iterate over the array from start (i) and end (j)
        int i = 0, j = arr.size() - 1;
        int sumFromStart = 0, sumFromEnd = 0;

        // Find the partition from the start of the array
        while (i < arr.size()) {
            sumFromStart += arr[i];
            // If we've reached the target sum, stop the loop
            if (sumFromStart == targetSum) {
                break;
            }
            ++i;
        }

        // Find the partition from the end of the array
        while (j >= 0) {
            sumFromEnd += arr[j];
            // If we've reached the target sum, stop the loop
            if (sumFromEnd == targetSum) {
                break;
            }
            --j;
        }

        // After finding the two partitions, check if there is at least one element between them
        return i < j - 1;
    }
int main(){
    vector<int> arr;
    // arr = [15, 20, -6, -17, -9, 1, 20, -1, 13]
    //arr = [0,2,1,-6,6,-7,9,1,2,0,1]
    arr.push_back(15);
    arr.push_back(20);
    arr.push_back(-6);
    arr.push_back(-17);
    arr.push_back(-9);
    arr.push_back(1);
    arr.push_back(20);
    arr.push_back(-1);
    arr.push_back(13);
    // arr.push_back(0);
    // arr.push_back(1);
    cout<< canThreePartsEqualSum(arr) << endl;

}