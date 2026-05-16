str = input("Enter the string : ")
str = str.split(" ")
dict_words = {}
for i in range(0,len(str)):
    count = 0
    for j in range(0,len(str)):
        if(str[i]==str[j]):
           count = count + 1
    dict_words[str[i]] = count 
print(dict_words)