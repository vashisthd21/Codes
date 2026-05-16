#include <iostream>
#include <vector>
#include <algorithm>
#include <cmath>
#include <map>

using namespace std;
vector<pair<int, double> > getFuzzySetAlgebraicDifference(const vector<pair<int, double> >& set1, const vector<pair<int, double> >& set2) {
    vector<pair<int, double> > result;

    for (size_t i = 0; i < set1.size(); i++) {
        if (set1[i].first != set2[i].first) {
            cout << "Error: Elements in both fuzzy sets must be the same.\n";
            return vector<pair<int, double> >(); 
        }
        
        if (set2[i].second == 1.0) {
            cout << "Error: Division by zero encountered (membership value in set2 is 1).\n";
            return vector<pair<int, double> >(); 
        }

        double diffValue = (set1[i].second - set2[i].second) / (1 - set2[i].second); // Algebraic difference formula
        result.push_back(make_pair(set1[i].first, diffValue));
    }

    return result;
}
vector<pair<int, double> > getFuzzySetAlgebraicSum(const vector<pair<int, double> >& set1, const vector<pair<int, double> >& set2) {
    vector<pair<int, double> > result;

    for (size_t i = 0; i < set1.size(); i++) {
        if (set1[i].first != set2[i].first) {
            cout << "Error: Elements in both fuzzy sets must be the same.\n";
            return vector<pair<int, double> >(); 
        }
        double sumValue = set1[i].second + set2[i].second - (set1[i].second * set2[i].second);
        result.push_back(make_pair(set1[i].first, sumValue));
    }

    return result;
}
// Function for Bounded Difference
vector<pair<int, double>> getFuzzySetBoundedDifference(const vector<pair<int, double>>& set1, const vector<pair<int, double>>& set2) {
    vector<pair<int, double>> result;

    for (size_t i = 0; i < set1.size(); i++) {
        if (set1[i].first != set2[i].first) {
            cout << "Error: Elements in both fuzzy sets must be the same.\n";
            return vector<pair<int, double> >(); 
        }

        double diffValue = max(0.0, set1[i].second - set2[i].second); // Bounded difference formula
        result.push_back(make_pair(set1[i].first, diffValue));
    }

    return result;
}

// Function for Bounded Sum
vector<pair<int, double>> getFuzzySetBoundedSum(const vector<pair<int, double>>& set1, const vector<pair<int, double>>& set2) {
    vector<pair<int, double>> result;

    for (size_t i = 0; i < set1.size(); i++) {
        if (set1[i].first != set2[i].first) {
            cout << "Error: Elements in both fuzzy sets must be the same.\n";
            return vector<pair<int, double> >(); 
        }
        double sumValue = min(1.0, set1[i].second + set2[i].second); 
        result.push_back(make_pair(set1[i].first, sumValue));
    }

    return result;
}

// Function for Cartesian Product
vector<pair<pair<int, int>, double>> getCartesianProduct(const vector<pair<int, double>>& set1, const vector<pair<int, double>>& set2) {
    vector<pair<pair<int, int>, double>> result;

    for (auto& element1 : set1) {
        for (auto& element2 : set2) {
            double minValue = min(element1.second, element2.second);
            result.push_back(make_pair(make_pair(element1.first, element2.first), minValue));
        }
    }

    return result;
}

// Function for Complement
vector<pair<int, double>> getFuzzySetComplement(const vector<pair<int, double>>& set) {
    vector<pair<int, double>> complementSet;
    for (auto& element : set) {
        complementSet.push_back(make_pair(element.first, 1.0 - element.second));
    }
    return complementSet;
}

// Function for Equality
bool areFuzzySetsEqual(const vector<pair<int, double>>& set1, const vector<pair<int, double>>& set2, double epsilon = 1e-6) {
    if (set1.size() != set2.size()) return false;

    for (size_t i = 0; i < set1.size(); i++) {
        if (set1[i].first != set2[i].first || fabs(set1[i].second - set2[i].second) > epsilon)
            return false;
    }
    return true;
}

// Function for Intersection
vector<pair<int, double>> getFuzzySetIntersection(const vector<pair<int, double>>& set1, const vector<pair<int, double>>& set2) {
    map<int, double> intersectionMap;

    for (auto& element1 : set1) {
        for (auto& element2 : set2) {
            if (element1.first == element2.first) {
                intersectionMap[element1.first] = min(element1.second, element2.second);
            }
        }
    }

    vector<pair<int, double>> intersectionSet;
    for (auto& element : intersectionMap) {
        intersectionSet.push_back(make_pair(element.first, element.second));
    }

    return intersectionSet;
}

// Function for Multiplication
vector<pair<int, double>> getFuzzySetMultiplication(const vector<pair<int, double>>& set1, const vector<pair<int, double>>& set2) {
    map<int, double> multiplicationMap;

    for (auto& element1 : set1) {
        for (auto& element2 : set2) {
            if (element1.first == element2.first) {
                multiplicationMap[element1.first] = element1.second * element2.second;
            }
        }
    }

    vector<pair<int, double>> multiplicationSet;
    for (auto& element : multiplicationMap) {
        multiplicationSet.push_back(make_pair(element.first, element.second));
    }

    return multiplicationSet;
}

// Function for Power
vector<pair<int, double>> getFuzzySetPower(const vector<pair<int, double>>& fuzzySet, double power) {
    vector<pair<int, double>> poweredSet;

    for (auto& element : fuzzySet) {
        poweredSet.push_back(make_pair(element.first, pow(element.second, power)));
    }

    return poweredSet;
}

// Function for Union
vector<pair<int, double>> getFuzzySetUnion(const vector<pair<int, double>>& set1, const vector<pair<int, double>>& set2) {
    map<int, double> unionMap;

    for (auto& element : set1) {
        unionMap[element.first] = element.second;
    }

    for (auto& element : set2) {
        if (unionMap.find(element.first) != unionMap.end()) {
            unionMap[element.first] = max(unionMap[element.first], element.second);
        } else {
            unionMap[element.first] = element.second;
        }
    }

    vector<pair<int, double>> unionSet;
    for (auto& element : unionMap) {
        unionSet.push_back(make_pair(element.first, element.second));
    }

    return unionSet;
}

// Function to print fuzzy set
void printFuzzySet(const vector<pair<int, double>>& fuzzySet) {
    for (auto& element : fuzzySet) {
        cout << "Element: " << element.first << ", Membership Value: " << element.second << endl;
    }
}

void printCartesianProduct(const vector<pair<pair<int, int>, double>>& cartesianProduct) {
    for (auto& pair : cartesianProduct) {
        cout << "(" << pair.first.first << ", " << pair.first.second << ") -> Membership Value: " << pair.second << endl;
    }
}

int main() {
    int n1, n2;
    cout << "Enter the number of elements in the first fuzzy set: ";
    cin >> n1;
    vector<pair<int, double>> fuzzySet1;
    cout << "Enter elements for the first fuzzy set (element membership_value):\n";
    for (int i = 0; i < n1; i++) {
        int element;
        double membership;
        cin >> element >> membership;
        fuzzySet1.push_back(make_pair(element, membership));
    }

    cout << "Enter the number of elements in the second fuzzy set: ";
    cin >> n2;
    vector<pair<int, double>> fuzzySet2;
    cout << "Enter elements for the second fuzzy set (element membership_value):\n";
    for (int i = 0; i < n2; i++) {
        int element;
        double membership;
        cin >> element >> membership;
        fuzzySet2.push_back(make_pair(element, membership));
    }

    // Perform all operations
    vector<pair<int, double>> aglebraicDiffSet = getFuzzySetAlgebraicDifference(fuzzySet1, fuzzySet2);
    vector<pair<int, double>> aglebraicSumSet = getFuzzySetAlgebraicSum(fuzzySet1, fuzzySet2);
    vector<pair<int, double>> boundedDiffSet = getFuzzySetBoundedDifference(fuzzySet1, fuzzySet2);
    vector<pair<int, double>> boundedSumSet = getFuzzySetBoundedSum(fuzzySet1, fuzzySet2);
    vector<pair<pair<int, int>, double>> cartesianProduct = getCartesianProduct(fuzzySet1, fuzzySet2);
    vector<pair<int, double>> complementSet1 = getFuzzySetComplement(fuzzySet1);
    vector<pair<int, double>> complementSet2 = getFuzzySetComplement(fuzzySet2);
    bool setsAreEqual = areFuzzySetsEqual(fuzzySet1, fuzzySet2);
    vector<pair<int, double>> intersectionSet = getFuzzySetIntersection(fuzzySet1, fuzzySet2);
    vector<pair<int, double>> multiplicationSet = getFuzzySetMultiplication(fuzzySet1, fuzzySet2);
    double power;
    cout << "Enter the power to raise the fuzzy sets: ";
    cin >> power;
    vector<pair<int, double>> poweredSet1 = getFuzzySetPower(fuzzySet1, power);
    vector<pair<int, double>> poweredSet2 = getFuzzySetPower(fuzzySet2, power);
    vector<pair<int, double>> unionSet = getFuzzySetUnion(fuzzySet1, fuzzySet2);

    // Print results
    cout << "\nAlgebraic Difference Fuzzy Set:\n";
    printFuzzySet(aglebraicDiffSet);
    cout << "\nAlgebraic Sum Fuzzy Set:\n";
    printFuzzySet(aglebraicSumSet);
    cout << "\nBounded Difference Fuzzy Set:\n";
    printFuzzySet(boundedDiffSet);
    cout << "\nBounded Sum Fuzzy Set:\n";
    printFuzzySet(boundedSumSet);
    cout << "\nCartesian Product Fuzzy Set:\n";
    printCartesianProduct(cartesianProduct);
    cout << "\nComplement of First Fuzzy Set:\n";
    printFuzzySet(complementSet1);
    cout << "\nComplement of Second Fuzzy Set:\n";
    printFuzzySet(complementSet2);
    cout << "\nAre the fuzzy sets equal? " << (setsAreEqual ? "Yes" : "No") << endl;
    cout << "\nIntersection of Fuzzy Sets:\n";
    printFuzzySet(intersectionSet);
    cout << "\nMultiplication of Fuzzy Sets:\n";
    printFuzzySet(multiplicationSet);
    cout << "\nPowered First Fuzzy Set:\n";
    printFuzzySet(poweredSet1);
    cout << "\nPowered Second Fuzzy Set:\n";
    printFuzzySet(poweredSet2);
    cout << "\nUnion of Fuzzy Sets:\n";
    printFuzzySet(unionSet);

    return 0;
}
