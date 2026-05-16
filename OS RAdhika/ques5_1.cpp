#include <iostream>
#include <vector>
#include <algorithm>
#include <string>
#include <sstream>
#include <thread>
#include <mutex>

std::mutex cout_mutex; 

void print_array(const std::vector<int>& arr, const std::string& label) {
    std::lock_guard<std::mutex> lock(cout_mutex);
    std::cout << label << ": [";
    for (size_t i = 0; i < arr.size(); ++i) {
        std::cout << arr[i] << (i < arr.size() - 1 ? ", " : "");
    }
    std::cout << "]" << std::endl;
}

std::vector<int> parse_array(const std::string& input) {
    std::vector<int> arr;
    std::stringstream ss(input);
    int num;
    while (ss >> num) {
        arr.push_back(num);
    }
    return arr;
}

void sort_ascending(std::vector<int> arr) {
    std::sort(arr.begin(), arr.end());
    print_array(arr, "Thread (Ascending)");
}

void sort_descending(std::vector<int> arr) {
    std::sort(arr.begin(), arr.end(), std::greater<int>());
    print_array(arr, "Thread (Descending)");
}

int main() {
    std::string input;
    std::cout << "Enter array elements (space-separated integers): ";
    std::getline(std::cin, input);

    std::vector<int> arr = parse_array(input);
    if (arr.empty()) {
        std::cerr << "Error: No valid integers entered." << std::endl;
        return 1;
    }

    print_array(arr, "Original array");

    std::thread t1(sort_ascending, arr);
    std::thread t2(sort_descending, arr);

    t1.join();
    t2.join();

    std::cout << "Main: All tasks completed." << std::endl;
    return 0;
}