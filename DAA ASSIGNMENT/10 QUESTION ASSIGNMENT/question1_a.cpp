#include<bits/stdc++.h>

using namespace std;

// Linear Search
int linearSearch(const vector<int>& arr, int target) {
   int comparisons = 0;
   for (int i = 0; i < arr.size(); i++) {
       comparisons++;
       if (arr[i] == target) {
           cout << "Linear Search Comparisons: " << comparisons << endl;
           return i;
       }
   }
   cout << "Linear Search Comparisons: " << comparisons << endl;
   return -1;
}

// Binary Search (for Binary Search Array should be sorted)
int binarySearch(const vector<int>& arr, int target) {
   int left = 0, right = arr.size() - 1;
   int comparisons = 0;
   while (left <= right) {
       comparisons++;
       int mid = left + (right - left) / 2;
       if (arr[mid] == target) {
           cout << "Binary Search Comparisons: " << comparisons << endl;
           return mid;
       }
       if (arr[mid] < target) left = mid + 1;
       else right = mid - 1;
   }
   cout << "Binary Search Comparisons : " << comparisons << endl;
   return -1;
}

int main() {
   vector<int> data = {34, 2, 31, 43, 75, 90, 17};  //Sample data
   int target = 17;

   // Linear Search
   int result = linearSearch(data, target);
   cout << "Result Index (for Linear Search): " << result << endl;

   sort(data.begin(), data.end());   // Sorting for Binary Search (bcoz binary Search is applicable only on Sorted Array)
   result = binarySearch(data, target);
   cout << "Result Index (for Binary Search): " << result << endl;

   return 0;
}
