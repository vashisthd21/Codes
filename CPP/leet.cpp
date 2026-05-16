// #include <vector>
// #include <iostream>
// #include <algorithm>

// class Solution {
// public:
//     int candy(std::vector<int>& ratings) {
//         int n = ratings.size();
//         if (n == 0) return 0;

//         std::vector<int> candies(n, 1);

//         // Left to right pass
//         for (int i = 1; i < n; ++i) {
//             if (ratings[i] > ratings[i - 1]) {
//                 candies[i] = candies[i - 1] + 1;
//             }
//         }

//         // Right to left pass
//         for (int i = n - 2; i >= 0; --i) {
//             if (ratings[i] > ratings[i + 1]) {
//                 candies[i] = std::max(candies[i], candies[i + 1] + 1);
//             }
//         }

//         // Calculate total candies
//         int result = 0;
//         for (int candy : candies) {
//             result += candy;
//         }

//         return result;
//     }
// };

// int main() {
//     Solution solution;
//     std::vector<int> ratings = {1,4,2,9,5,0,7,6,6}; // Example input
//     int result = solution.candy(ratings);
//     std::cout << "Total candies needed: " << result << std::endl; // Output should be 5
//     return 0;
// }

// map<int, std::set<char>> colors;
//         for(int i = 0;i<rings.length();i++){
//             colors[rings[i+1]].insert(rings[i]);
//         }
//         int count = 0;
//         // for(int i =0;i < colors.size();i++){
//         //     if(colors[i].size() == 3){
//         //         count++;
//         //     }
//         // }
//         for (const auto& entry : colors) {
//         if (entry.second.size() == 3) { // Check if there are 3 unique colors
//             count++;
//         }
//     }
//         return count;
#include <iostream>
#include <sstream>
#include <vector>
#include <string>

bool areSentencesSimilar(const std::string& sentence1, const std::string& sentence2) {
    std::istringstream stream1(sentence1);
    std::istringstream stream2(sentence2);
    
    std::vector<std::string> words1, words2;
    std::string word;
    
    while (stream1 >> word) {
        words1.push_back(word);
    }
    
    while (stream2 >> word) {
        words2.push_back(word);
    }
    int prefixLength = 0;
    while (prefixLength < words1.size() && prefixLength < words2.size() && 
           words1[prefixLength] == words2[prefixLength]) {
        prefixLength++;
    }

    int suffixLength = 0;
    while (suffixLength < (words1.size() - prefixLength) && 
           suffixLength < (words2.size() - prefixLength) && 
           words1[words1.size() - 1 - suffixLength] == words2[words2.size() - 1 - suffixLength]) {
        suffixLength++;
    }

    int remainingWords1 = words1.size() - prefixLength - suffixLength;
    int remainingWords2 = words2.size() - prefixLength - suffixLength;

    if (remainingWords1 == 0 || remainingWords2 == 0) {
        return true;
    }

    return false; 
}

int main() {
    std::string sentence1 = "of";
    std::string sentence2 = "A lot of words";

    std::cout << std::boolalpha << areSentencesSimilar(sentence1, sentence2) << std::endl; // Should print false

    return 0;
}
