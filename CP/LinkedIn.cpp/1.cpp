// 1011110101110011011100100
#include <iostream>
#include <cmath>
#include <string>
#include <map>
#include <vector>
#include <limits>

using namespace std;

// Function to convert a binary string to RGB values
vector<int> binaryToRGB(const string &binaryStr) {
    int r = stoi(binaryStr.substr(0, 8), nullptr, 2);  // First 8 bits for Red
    int g = stoi(binaryStr.substr(8, 8), nullptr, 2);  // Next 8 bits for Green
    int b = stoi(binaryStr.substr(16, 8), nullptr, 2); // Last 8 bits for Blue
    return {r, g, b};
}

// Function to calculate the Euclidean distance between two RGB values
double euclideanDistance(const vector<int> &rgb1, const vector<int> &rgb2) {
    return sqrt(pow(rgb1[0] - rgb2[0], 2) + pow(rgb1[1] - rgb2[1], 2) + pow(rgb1[2] - rgb2[2], 2));
}

// Function to find the closest color or return "ambiguous" if there are multiple closest colors
string closestColor(const string &binaryStr) {
    // Convert binary string to RGB
    vector<int> pixelRGB = binaryToRGB(binaryStr);

    // Define pure colors and their RGB values
    map<string, vector<int>> colors = {
        {"Red", {255, 0, 0}},
        {"Green", {0, 255, 0}},
        {"Blue", {0, 0, 255}},
        {"White", {255, 255, 255}},
        {"Black", {0, 0, 0}}
    };

    // Map to store distances to each color
    map<string, double> distances;
    double minDistance = numeric_limits<double>::max(); // Initialize with maximum possible value
    vector<string> result;
    // Find the minimum distance
    for (const auto &color : colors) {
        double dist = euclideanDistance(pixelRGB, color.second);
        cout<<dist<<endl;
        if(dist < minDistance){
            minDistance = dist;
            result.push_back(color.first);
        }
        if(dist == minDistance){
            return "Ambigious";
        }
        // distances[color.first] = dist;
        // minDistance = min(minDistance, dist);
    }
    for(string str: result){
        cout<<str<<endl;
    }
    return result[result.size()-1];
    // Find all colors with the minimum distance
    // vector<string> closestColors;
    // for (const auto &color : distances) {
    //     if (fabs(color.second - minDistance) < 1e-9) { // Handle floating-point precision issues
    //         closestColors.push_back(color.first);
    //     }
    // }

    // // Return result
    // if (closestColors.size() == 1) {
    //     return closestColors[0];
    // } else {
    //     return "ambiguous";
    // }
}

int main() {
    string binaryStr;

    // Test case: You can change the binary string as needed
    cout << "Enter 24-bit binary string: ";
    cin >> binaryStr;

    cout << "Closest Color: " << closestColor(binaryStr) << endl;
    return 0;
}