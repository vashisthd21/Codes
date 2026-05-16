# # # dict_word = {"1":"one","2":"two","3":"three","4":"Four","5":"Five","6":"six","7":"seven","8":"eight","9":"nine","0":"zero"}
# # # def numToString(num,dict_word):
    
# # #     for i in range(len(num)):
# # #         for j in range(0,9):
# # #             if(num[i] == str(j)):
# # #                 match j:
# # #                     case 0:print(dict_word["0"],end=" ")
# # #                     case 1:print(dict_word["1"],end=" ")
# # #                     case 2:print(dict_word["2"],end=" ")
# # #                     case 3:print(dict_word["3"],end=" ")
# # #                     case 4:print(dict_word["4"],end=" ")
# # #                     case 5:print(dict_word["5"],end=" ")
# # #                     case 6:print(dict_word["6"],end=" ")
# # #                     case 7:print(dict_word["7"],end=" ")
# # #                     case 8:print(dict_word["8"],end=" ")
# # #                     case 9:print(dict_word["9"],end=" ")
# # #     # for i in range(len(num)):
# # #     #     val = dict[num[i]]
# # #     #     print(val)
# # # num=input("Enter a number:")

# # # numToString(num,dict_word)


# # # dict_word = {"1":"one","2":"two","3":"three","4":"Four","5":"Five","6":"six","7":"seven","8":"eight","9":"nine","0":"zero"}
# # # for key in dict_word:
# # #     print(key,":",str(dict_word[key]))

sentence = input("Enter the sentence : ")
vowels = "AEIOUaeiou"
vowel = 0
consonant = 0
for i in range(len(sentence)):
    flag = False
    space = False
    for j in range(len(vowels)):
        if(sentence[i] == vowels[j]):
            flag = True
            continue
        if(sentence[i] == " "):
            space = True
    if ((flag == True) & (space == False)):
        vowel += 1
    elif((flag == False) & (space == False)):
        consonant += 1

print("No of vowels in sentence is : ",vowel)
print("No of consonants in sentence is : ",consonant)


# # # import math
# # # class Circle:
# # #     def __init__(self,radius = 1):
# # #         self.__radius = radius
# # #     def getRadius(self):
# # #         return self.__radius
# # #     def getPerimeter(self):
# # #         return 2*self.__radius*math.pi
# # #     def getArea(self):
# # #         return math.pi*(self.__radius ** 2)
    
# # # c1 = Circle(5)
# # # area = c1.getArea()
# # # print(area)

# class A:
#     def __init__(self,i):
#         self.__i = 1
#     def getvalue(self):
#         return self.__i
# def main():
#     a = A(5)
#     print(a.getvalue())
    
# main()

# # # class A:
# # #     def __init__(self,on):
# # #         self.__on = not on

# # # def main():
# # #     a = A(False)
# # #     print(a.on)

# # # main()

# # # class Num():
# # #     def __init__(self):
# # #         pass
# # #     def print(self,num):
# # #         print(num)

# # # classs= Num()
# # # classs.print(7)  

# # class Rectangle():
# #     def __init__(self,length,breadth):
# #         self.length=length
# #         self.breadth=breadth
# #     def setLength(self,newLength):
# #         self.length=newLength
# #         return self.length
# #     def setBreadth(self,newBreadth):
# #         self.breadth=newBreadth
# #         return newBreadth
# #     def getLength(self):
# #         return self.length
# #     def getBreadth(self):
# #         return self.breadth
# #     def area(self):
# #         return (self.length*self.breadth)
# #     def perimeter(self):
# #         return 2*(self.length+self.breadth)
# # rect1=Rectangle(2,3)
# # print("Length is:" ,(rect1.getLength()))
# # print("Breadth is:" ,(rect1.getBreadth()))
# # print("New length is:" ,(rect1.setLength(4)))
# # print("New breadth is:" ,(rect1.setBreadth(5)))
# # print("Area is:",rect1.area())
# # print("Perimeter is:",rect1.perimeter())

# class Student():
#     def __init__(self,rollNum,name,stream):
#         self.rollNum=rollNum
#         self.name=name
#         self.marksList=list()
#         self.stream=stream
#         self.grade={}
#     def setMarks(self):
#         for i in range(5):
#             marks=int(input("Enter marks of subject "+str(i+1)+ " : "))
#             self.marksList.append(marks)
#     def getStream(self):
#         return self.stream
#     def getPercentage(self):
#         sum =0
#         for i in range(5):
#             sum += (self.marksList[i])
#         self.percentage = sum / 5
#     def getGrade(self):
#         for i in range(5):
#             list=(self.marksList[i])
#             if list>=90:
#                 self.grade[i+1] = "A"
#             elif list>=80 and list<90:
#                 self.grade[i+1] = "B"
#             elif list>=65 and list<80:
#                 self.grade[i+1] = "C"
#             elif list>=40 and list<65:
#                 self.grade[i+1] = "D"
#             else:
#                 self.grade[i+1] = "E"
#         print(self.grade)
#     def getDivision(self):
#         percentage = self.percentage
#         if percentage>=60:
#             self.division="I"
#         if percentage>=50 and self.percentage <60:
#             self.division="II"
#         if percentage>=35 and self.percentage<50:
#             self.division="III"
#         print(self.division)

# student = Student(3126,"Radhika","IT")
# print("Name of student is: "+ str(student.name))
# print("Roll number of student is : " +str(student.rollNum))
# print("Stream of student is : "+str(student.stream))
# student.setMarks()
# student.getGrade()
# student.getPercentage()
# student.getDivision()

# class Bank():
#     def __init__(self,name,accNum,type,amount):
#         self.name=name
#         self.accNum=accNum
#         self.type=type
#         self.amount=amount
#     def deposit(self,depositedAmount):
#         self.amount= self.amount+depositedAmount
#         print("Total amount after depositing " + str(depositedAmount)+" pp is: "+str(self.amount))
#     def withdrawal(self,withdrawalAmount):
#         if withdrawalAmount>self.amount:
#             print("Insufficient Balance.")
#         else:
#             self.amount=self.amount-withdrawalAmount
#             print("Total amount after withdrawing " + str(withdrawalAmount)+" is: "+str(self.amount))
#     def findInterest(self):
#         if self.amount>=500000:
#             self.interest=8
#         elif self.amount>=300000 and self.amount<500000:
#             self.interest=7
#         elif self.amount>=100000 and self.amount<300000:
#             self.interest=5
#         else:
#             self.interest=3
#         print("Interest Rate on current amount is: " + str(self.interest))
# bank=Bank("Radhika",123103126,"Savings",500000)
# bank.deposit(100000)
# bank.withdrawal(200000)
# bank.findInterest()

# class Item():
#     def __init__(self,name,price,quantity):
#         self.name=name
#         self.price=price
#         self.quantity=quantity
#     def purchase(self,purchasedItems):
#         self.quantity=self.quantity-purchasedItems
#     def increaseStock(self,increasedStock):
#         self.quantity=self.quantity+increasedStock
#     def __str__(self):
#         return "Name of item : " + self.name + "\nPrice of item : " + str(self.price) + "\nQuantity of stock after purchasing and increasing stock : " + str(self.quantity)
    
# item=Item("Python Book",500,5)
# item.purchase(2)
# item.increaseStock(10)
# print(item.__str__()) 

# def unique_common(list1,list2):
#     set1 = set(list1)
#     set2 = set(list2)
#     set3 = set1 & set2
#     new_list = list(set3)
#     new_list.sort()
#     if(len(new_list) == 0):
#         return None
#     else:
#         return new_list
    
# # list1 = [5,6,-7,8,8,9,9,10]
# # list2 = [2,4,8,8,5,-7]
# list1 = [5,6,7,9]
# list2 = [3,2,3,2]
# final_list = unique_common(list1,list2)
# print(final_list)
# # person.py

# # class Person:
# #     def __init__(self):
# #         pass


# # class Student(Person):
# #     def __init__(self,name,rollNum,class_,totalMarks,year):
# #         self.name = name 
# #         self.rollNum = rollNum
# #         self.class_ = class_
# #         self.totalMarks = totalMarks
# #         self.year = year
# #     def percentage(self):
# #         pass

# # class Grad(Student):
# #     def __init__(self,name,rollNum,class_,totalMarks,year):
# #         super.__init__(name,rollNum,class_,totalMarks,year)
# #     def percentage(self):
# #         self.percentageValue = (self.totalMarks / 600)*100


from datetime import datetime

# Getting Datetime from timestamp
date_time = datetime.fromtimestamp(1887639468)
print("Datetime from timestamp:", date_time)

# import sys
# class MyDate():
#     def init(self,date,month,year):
#         self.date=date
#         self.month=month
#         self.year=year
#     def eq(self,other):
#         if isinstance(other,MyDate):
#             return (self.date==other.date) and (self.month==other.month) and (self.year==other.year)
#         else:
#             print("Type mismatch.")
#             sys.exit()
# date1=MyDate(13,5,2005)
# date2=MyDate(13,6,2005)
# print(date1==date2)

# class Point():
#     def init(self,x,y):
#         self.x=x
#         self.y=y
#     def add(self,other):
#         x=self.x + other.x
#         y=self.y + other.y
#         return Point(x,y)
#     def str(self):
#         return str((self.x,self.y))
# point1=Point(2,3)
# point2=Point(3,4)
# print(point1+point2)

# class Point():
#     def init(self,x,y):
#         self.x=x
#         self.y=y
#     def sub(self,other):
#         x=self.x-other.x
#         y=self.y-other.y
#         return Point(x,y)
#     def str(self):
#         return str((self.x,self.y))
# point1=Point(5,6)
# point2=Point(2,3)
# print(point1-point2)

import sys
class LessThan():
    def __init__(self,date,month,year):
        self.date=date
        self.month=month
        self.year=year
    def __lt__(self,other):
        if isinstance(other,LessThan):
            if self.year<other.year:
                answer=True
            elif self.year==other.year and self.month<other.month:
                answer=True
            elif self.year==other.year and self.month==other.month and self.date<other.date:
                answer=True
            else:
                answer=False
            return answer
        else:
            print("Type mismatch.")
            sys.exit()
date1=LessThan(13,3,2009)
date2=LessThan(13,4,2005)
print(date1<date2)