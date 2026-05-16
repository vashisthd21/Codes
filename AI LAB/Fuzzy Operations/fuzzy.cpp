#include<iostream>
#include<vector>
#include<algorithm> // for max, min
#include <math.h>
using namespace std;

class Set {
    public:
        int element;
        float membership_value;

        Set(int element, float membership_value) {
            this->element = element;
            this->membership_value = membership_value;
        }
};
vector<Set> getCartesianProductWithAlgebraicSum(const vector<Set>& set1, const vector<Set>& set2) {
    vector<Set> result;

    int i = 0;
    while (i < set1.size() && i < set2.size()) {
        if (set1[i].element == set2[i].element) {
            float alg_sum = set1[i].membership_value + set2[i].membership_value - (set1[i].membership_value * set2[i].membership_value);
            result.push_back(Set(set1[i].element, alg_sum));
        }
        i++;
    }

    return result;
}
vector<Set> unionOfSets(vector<Set> s1, vector<Set> s2) {
    vector<Set> ans;
    int i = 0;
    while(i < s1.size() && i < s2.size()) {
        if (s1[i].element == s2[i].element) {
            float max_membership_value = max(s1[i].membership_value, s2[i].membership_value);
            ans.push_back(Set(s1[i].element, max_membership_value));
        }
        i++;
    }
    return ans;
}

vector<Set> intersectionOfSets(vector<Set> s1, vector<Set> s2) {
    vector<Set> ans;
    int i = 0;
    while(i < s1.size() && i < s2.size()) {
        if(s1[i].element == s2[i].element) {
            float min_membership_value = min(s1[i].membership_value, s2[i].membership_value);
            ans.push_back(Set(s1[i].element, min_membership_value));
        }
        i++;
    }
    return ans;
}

vector<Set> complimentOfSet(vector<Set> s1) {
    vector<Set> ans;
    for(int i = 0; i < s1.size(); i++) {
        ans.push_back(Set(s1[i].element, 1 - s1[i].membership_value));
    }
    return ans;
}

vector<Set> equalityOfSets(vector<Set> s1, vector<Set> s2) {
    vector<Set> ans;
    if (s1.size() == s2.size()) {
        for (int i = 0; i < s1.size(); i++) {
            if (s1[i].element == s2[i].element && s1[i].membership_value == s2[i].membership_value) {
                ans.push_back(Set(s1[i].element, 1.0)); // They are equal
            } else {
                ans.push_back(Set(s1[i].element, 0.0)); // They are not equal
            }
        }
    }
    return ans;
}

vector<Set> boundedSumOfSets(vector<Set> s1, vector<Set> s2) {
    vector<Set> ans;
    int i = 0;
    while (i < s1.size() && i < s2.size()) {
        if (s1[i].element == s2[i].element) {
            float bounded_sum = min(1.0f, s1[i].membership_value + s2[i].membership_value);
            ans.push_back(Set(s1[i].element, bounded_sum));
        }
        i++;
    }
    return ans;
}

vector<Set> boundedDifferenceOfSets(vector<Set> s1, vector<Set> s2) {
    vector<Set> ans;
    int i = 0;
    while (i < s1.size() && i < s2.size()) {
        if (s1[i].element == s2[i].element) {
            float bounded_diff = max(0.0f, s1[i].membership_value - s2[i].membership_value);
            ans.push_back(Set(s1[i].element, bounded_diff));
        }
        i++;
    }
    return ans;
}

vector<Set> algebraicSumOfSets(vector<Set> s1, vector<Set> s2) {
    vector<Set> ans;
    int i = 0;
    while (i < s1.size() && i < s2.size()) {
        if (s1[i].element == s2[i].element) {
            float alg_sum = s1[i].membership_value + s2[i].membership_value - (s1[i].membership_value * s2[i].membership_value);
            ans.push_back(Set(s1[i].element, alg_sum));
        }
        i++;
    }
    return ans;
}

vector<Set> algebraicProductOfSets(vector<Set> s1, vector<Set> s2) {
    vector<Set> ans;
    int i = 0;
    while (i < s1.size() && i < s2.size()) {
        if (s1[i].element == s2[i].element) {
            float alg_prod = s1[i].membership_value * s2[i].membership_value;
            ans.push_back(Set(s1[i].element, alg_prod));
        }
        i++;
    }
    return ans;
}

vector<Set> powerOfSet(vector<Set> s1, float power) {
    vector<Set> ans;
    for (int i = 0; i < s1.size(); i++) {
        float powered_membership_value = pow(s1[i].membership_value, power);
        ans.push_back(Set(s1[i].element, powered_membership_value));
    }
    return ans;
}

int main() {
    int n1; 
    cout << "Enter the number of elements in set1 : ";
    cin >> n1;
    vector<Set> set1,set2;
    for (int i = 0; i < n1; ++i) {
        int element;
        float membership_value;
        cout << "Enter element (int) and membership value (float): ";
        // cout << "Enter element " << i + 1 << " (int) and membership value " << i + 1 << " (float): ";
        cin >> element >> membership_value;

        set1.push_back(Set(element, membership_value));
    }
    cout<<endl;
    int n2; 
    cout << "Enter the number of elements in set2 : ";
    cin >> n2;
    for (int i = 0; i < n2; ++i) {
        int element;
        float membership_value;
        cout << "Enter element (int) and membership value (float): ";
        cin >> element >> membership_value;

        set2.push_back(Set(element, membership_value));
    }
    cout<<endl;
    vector<Set> result1 = unionOfSets(set1, set2);
    vector<Set> result2 = intersectionOfSets(set1, set2);
    vector<Set> result3 = equalityOfSets(set1, set2);
    vector<Set> result4 = boundedSumOfSets(set1, set2);
    vector<Set> result5 = boundedDifferenceOfSets(set1, set2);
    vector<Set> result6 = algebraicSumOfSets(set1, set2);
    vector<Set> result7 = algebraicProductOfSets(set1, set2);
    vector<Set> result8 = powerOfSet(set1, 2.0); // By default use power 2
    vector<Set> result9 = getCartesianProductWithAlgebraicSum(set1,set2);

    cout<<"Compliment of Set1 :"<<endl;
    vector<Set> complimentSet1 = complimentOfSet(set1);
    for(auto &s : complimentSet1){
        cout<<"Element: "<<s.element<<", Membership Value: "<<s.membership_value<<endl;
    }
    cout<<endl;
    cout<<"Compliment of Set2 :"<<endl;
    vector<Set> complimentSet2 = complimentOfSet(set2);
    for(auto &s : complimentSet2){
        cout<<"Element: "<<s.element<<", Membership Value: "<<s.membership_value<<endl;
    }
    cout<<endl;
    cout << "Resultant Set after union operation: " << endl;
    for (auto &s : result1) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after intersection operation: " << endl;
    for (auto &s : result2) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after equality operation: " << endl;
    for (auto &s : result3) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after bounded sum operation: " << endl;
    for (auto &s : result4) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after bounded difference operation: " << endl;
    for (auto &s : result5) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after algebraic sum operation: " << endl;
    for (auto &s : result6) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after algebraic product operation: " << endl;
    for (auto &s : result7) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after power operation: " << endl;
    for (auto &s : result8) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    cout << "Resultant Set after Cartesian Product : " << endl;
    for (auto &s : result9) {
        cout << "Element: " << s.element << ", Membership Value: " << s.membership_value << endl;
    }
    cout << endl;

    return 0;
}
