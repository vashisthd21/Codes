#include<stdio.h>
#include<string.h>
void reverse(char sentence[200]){
    int len = strlen(sentence);
    for(int i=0,j=len-1;i<j;i++,j--){
        char val = sentence[i];
        sentence[i] = sentence[j];
        sentence[j] = val;
    }
    int start = 0;
    for (int i = 0; i <= len;i++) {
        if (sentence[i] == ' ' || sentence[i] == '\0') {
            int end = i - 1;
            while (start < end) {
                char temp = sentence[start];
                sentence[start] = sentence[end];
                sentence[end] = temp;
                ++start;
                --end;
            }
            start = i + 1;
        }
    }
}
int main(){
    char sentence[200];
    printf("Enter the sentence you want to reverse : ");
    gets(sentence);
    
    int length = strlen(sentence);

    reverse(sentence);
    printf("Reversed sentence is : ");
    for(int i=0;i<length;i++)
    {
        printf("%c",sentence[i]);
    }
}