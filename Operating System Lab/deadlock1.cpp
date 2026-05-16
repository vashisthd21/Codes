#include<iostream>
#include<thread>
#include<mutex>
#include<chrono>
using namespace std;
mutex mutex1;
mutex mutex2;
void thread1() {
    lock_guard<mutex> lock1(mutex1);
    cout << "Thread 1 locked mutex1, waiting for mutex2..." << endl;
    this_thread::sleep_for(chrono::milliseconds(100));
    lock_guard<mutex> lock2(mutex2);
    cout << "Thread 1 locked mutex2!" << endl;
}
void thread2() {
    lock_guard<mutex> lock2(mutex2);
    cout << "Thread 2 locked mutex2, waiting for mutex1..." << endl;
    this_thread::sleep_for(chrono::milliseconds(100));
    lock_guard<mutex> lock1(mutex1);
    cout << "Thread 2 locked mutex1!" << endl;
}
int main() {
    thread t1(thread1);
    thread t2(thread2);
    t1.join();
    t2.join();
    return 0;
}