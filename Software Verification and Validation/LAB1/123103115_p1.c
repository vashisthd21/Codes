#include<stdio.h>
#include<string.h>
int findIndex(char* s, char* sub) {
    int n = strlen(s);
    int m = strlen(sub);
    for (int i = 0;i <= n - m;i++) {
        int j = 0;
        while (j < m && s[i + j] == sub[j]) {
            j++;
        }
        if (j == m) {
            return i;
        }
    }
    return -1;
}

int main() {
    int n,m;
    printf("Enter size of string : ");
    scanf("%d",&n);
    printf("Enter size of substring : ");
    scanf("%d",&m);
    char s[n], sub[m];
    printf("Enter the string: ");
    scanf("%s",s);
    printf("Enter the substring: ");
    scanf("%s",sub);

    int ans = findIndex(s, sub);
    printf("%d\n", ans);
    return 0;
}
