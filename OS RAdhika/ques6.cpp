#include <iostream>
#include <pthread.h>
#include <semaphore.h>
#include <unistd.h>
#include <vector>
#include <cstdlib>
#include <ctime>

#define BUFFER_SIZE 5
#define ITEMS_TO_PROCESS 10

std::vector<int> buffer;
int items_produced = 0;
int items_consumed = 0;

sem_t mutex, empty, full;

void* producer(void* arg) {
    while (items_produced < ITEMS_TO_PROCESS) {
        int item = rand() % 100 + 1;
        
        sem_wait(&empty);
        sem_wait(&mutex);
        
        buffer.push_back(item);
        std::cout << "Produced: " << item << ", Buffer: [";
        for (size_t i = 0; i < buffer.size(); ++i) {
            std::cout << buffer[i] << (i < buffer.size() - 1 ? ", " : "");
        }
        std::cout << "]" << std::endl;
        
        sem_post(&mutex);
        sem_post(&full);
        
        items_produced++;
        usleep(rand() % 500000);
    }
    return nullptr;
}

void* consumer(void* arg) {
    while (items_consumed < ITEMS_TO_PROCESS) {
        sem_wait(&full);
        sem_wait(&mutex);
        
        int item = buffer.front();
        buffer.erase(buffer.begin());
        std::cout << "Consumed: " << item << ", Buffer: [";
        for (size_t i = 0; i < buffer.size(); ++i) {
            std::cout << buffer[i] << (i < buffer.size() - 1 ? ", " : "");
        }
        std::cout << "]" << std::endl;
        
        sem_post(&mutex);
        sem_post(&empty);
        
        items_consumed++;
        usleep(rand() % 700000);
    }
    return nullptr;
}

int main() {
    srand(time(nullptr));
    
    sem_init(&mutex, 0, 1);
    sem_init(&empty, 0, BUFFER_SIZE);
    sem_init(&full, 0, 0);
    
    pthread_t producer_thread, consumer_thread;
    pthread_create(&producer_thread, nullptr, producer, nullptr);
    pthread_create(&consumer_thread, nullptr, consumer, nullptr);
    
    pthread_join(producer_thread, nullptr);
    pthread_join(consumer_thread, nullptr);
    
    sem_destroy(&mutex);
    sem_destroy(&empty);
    sem_destroy(&full);
    
    std::cout << "Production and consumption complete." << std::endl;
    return 0;
}
