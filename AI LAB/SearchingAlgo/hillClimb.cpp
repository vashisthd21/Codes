#include<iostream>
#include<cstdlib>
#include<ctime>
using namespace std;
double objectiveFunction(double x){
    return -((x-3) * (x-3)) + 10;
}
double hillClimb(double start, double step, int maxIterations){
    double currentX = start;
    double currentValue = objectiveFunction(currentX);

    for(int i = 0;i < maxIterations;i++){
        double nextX = currentX + step;
        double prevX = currentX - step;
        double nextValue = objectiveFunction(nextX);
        double prevValue = objectiveFunction(prevX);
        if(nextValue > currentValue){
            currentX = nextX;
            currentValue = nextValue;
        }
        else if(prevValue > currentValue){
            currentX = prevX;
            currentValue = prevValue;
        }
        else{
            break;
        }
    }
    return currentX;
}
int main(){
    double start = 0;
    double step = 0.1;
    int maxIterations = 100;
    cout<<"Starting point : "<<start<<endl;
    double optimalX = hillClimb(start,step,maxIterations);
    cout<<"Optimal x : "<<optimalX<<endl;
    cout<<"Optimal Value : "<<objectiveFunction(optimalX)<<endl;
    return 0;
}