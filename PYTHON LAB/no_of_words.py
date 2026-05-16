str = str(input("Enter the sentance : "))
str = str.split(" ")
# print(str)
new_set = set(str)
string=list(new_set)
dict = {}
# print(new_set)
for x in range(len(string)):
    count = 0
    for y in range(len(str)):
        if string[x]==str[y]:
            count += 1
    dict[string[x]] = count
print(dict)