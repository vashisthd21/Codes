#include <iostream>
#include <thread>
#include <mutex>
#include <chrono>
using namespace std;
std::mutex mutex1;
std::mutex mutex2;

// Thread 1 tries to lock mutex1 and then mutex2
void thread1() {
    std::lock_guard<std::mutex> lock1(mutex1);
    std::cout << "Thread 1 locked mutex1, waiting for mutex2..." << std::endl;

    std::this_thread::sleep_for(std::chrono::milliseconds(100)); // Simulate work

    std::lock_guard<std::mutex> lock2(mutex2);  // This will cause deadlock
    std::cout << "Thread 1 locked mutex2!" << std::endl;
}

// Thread 2 tries to lock mutex2 and then mutex1
void thread2() {
    std::lock_guard<std::mutex> lock2(mutex2);
    std::cout << "Thread 2 locked mutex2, waiting for mutex1..." << std::endl;

    std::this_thread::sleep_for(std::chrono::milliseconds(100)); // Simulate work

    std::lock_guard<std::mutex> lock1(mutex1);  // This will cause deadlock
    std::cout << "Thread 2 locked mutex1!" << std::endl;
}

int main() {
    std::thread t1(thread1);
    std::thread t2(thread2);

    t1.join();
    t2.join();

    return 0;
}
