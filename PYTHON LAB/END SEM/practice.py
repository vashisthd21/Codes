# # # def change(list1):
# # #     set1 = set(list1)
# # #     return list(set1)

# # # list1 = [1,2,3,1,2,3,6,6,7,8,9,10]
# # # list1 = change(list1)
# # # print(list1)

# # def cumulativeList(list1):
# #     list2 = []
# #     sum = 0
# #     for i in range(0,len(list1)):
# #         sum+=list1[i]
# #         list2.append(sum)
# #     return list2
# # #     for i in range(0,len(list1)):
# # #         sum=0
# # #         for j in range(0,i+1):
# # #             sum+=list1[i]
# # #         list2.append(sum)
# # #     print(list2)
# # list1 = [1,2,3,4]
# # list2 = cumulativeList(list1)
# # print(list2)

# def calcFrequency(sentence):
#     dict_word = {}
#     for i in range(len(sentence)):
#         count = 0
#         if(sentence[i]== ' '):
#                 continue
#         for j in range(len(sentence)):
            
#             if(sentence[i]==sentence[j]):
#                 count+=1
#         dict_word[sentence[i]] = count
    
#     print(dict_word)

# sentence=input("Enter a sentence:")
# calcFrequency(sentence)

# dict={"1":"one","2":"two","3":"three","4":"Four","5":"Five","6":"six","7":"seven","8":"eight","9":"nine","0":"zero"}
# def numToString(num,dict):
#     for i in num:
#         print(str(dict[i]), end=" ")
# num=(input("Enter a number:"))
# numToString(num,dict)

# Write a  Python program to combine two dictionary by adding values for common keys.


dict1={}
dict2={}
n=int(input("Enter number of keys to be taken:"))
def addTwoDict(dict1,dict2,n):
    for i in range(0,n):
        print("Enter keys and values for dict 1:")
        key = input("Enter key : ")
        val = int(input("Enter value :"))
        dict1[key] = val
        print("Now enter for dict 2:")
        key = input("Enter key : ")
        val = int(input("Enter value :"))
        dict2[key] = val
addTwoDict(dict1,dict2,n)
list1 = list(dict1.keys())
list2 = list(dict2.keys())
list3 = list(dict1.values())
list4 = list(dict2.values())
list5={}
for i in range(n):
    flag = True
    for j in range(n):
        if(list1[i]==list2[j]):
            sum=list3[i]+list4[j]
            flag = False
        list5[list1[i]] = sum
    if(flag == True):
        list5[list1[i]] = list3[i]
        list5[list2[i]] = list4[i]
        
print(list5)