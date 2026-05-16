#include <iostream>
#include <cmath>
using namespace std;

double evaluatePosition(double position) {
    return 10 - pow(position - 3, 2);
}

double findPeak(double initialPos, double increment, int maxSteps) {
    double currentPos = initialPos;
    double currentHeight = evaluatePosition(currentPos);
    int stepCount = 0;

    while (stepCount < maxSteps) {
        double rightPos = currentPos + increment;
        double leftPos = currentPos - increment;
        
        double rightHeight = evaluatePosition(rightPos);
        double leftHeight = evaluatePosition(leftPos);
        
        if (rightHeight > currentHeight) {
            currentPos = rightPos;
            currentHeight = rightHeight;
        }
        else if (leftHeight > currentHeight) {
            currentPos = leftPos;
            currentHeight = leftHeight;
        }
        else {
            return currentPos;
        }
        
        stepCount++;
    }
    
    return currentPos;
}

int main() {
    double startingPoint = 0.0;
    double moveSize = 0.2;
    int maxAttempts = 20;
    
    cout << "Initial position: " << startingPoint << endl;
    
    double bestPosition = findPeak(startingPoint, moveSize, maxAttempts);
    
    cout << "Best position found: " << bestPosition << endl;
    cout << "Maximum height: " << evaluatePosition(bestPosition) << endl;
    
    return 0;
}