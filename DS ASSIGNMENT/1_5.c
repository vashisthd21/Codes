#include<stdio.h>
#include<string.h>
void reverse(char* str){
    int length = strlen(str);
    for(int i=0,j=length-1;i<j;i++,j--){
        char temp = str[i];
        str[i] = str[j];
        str[j] = temp;
    }
    int start = 0;
    for (int i = 0; i <= length;i++) {
        if (str[i] == ' ' || str[i] == '\0') {
            int end = i - 1;
            while (start < end) {
                char temp = str[start];
                str[start] = str[end];
                str[end] = temp;
                start++;end--;
            }
            start = i + 1;
        }
    }
}
void display(char* str){
    int length = strlen(str);
    for(int i=0;i<length;i++)
    {
        printf("%c",str[i]);
    }
}
int main(){
    char sentence[200];
    printf("Enter the sentence you want to reverse : ");
    gets(sentence);

    reverse(sentence);
    printf("Reversed sentence is : ");
    display(sentence);
}