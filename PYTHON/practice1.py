# Write a program to read two numbers from user & add, Subtract, Multiply these two numbers.
'''x = int(input('Enter 1st number '))
y = int(input('Enter 2nd number '))
print("Sum of two numbers is", x+y)
print("Subtraction of two numbers is", x-y)
print("Multiplication of two numbers is", x*y)'''
# 2.	Write a program to find area of a circle. Once completed, change  this program to find area
# & perimeter of triangle as well as rectangle
'''x = float(input("Enter radius "))
# import math
area_of_circle=3.14*x**2
peri_of_circle=2*3.14*x
print("Area of Circle=",area_of_circle)
print("Perimeter of Circle=",peri_of_circle)'''
# for a triangle
import math
'''side1 = float(input("Enter length of first side: "))
side2 = float(input("Enter length of second side: "))
side3 = float(input("Enter length of third side: "))
# Calculate the semi-perimeter
s = (side1 + side2 + side3)/2
area = math.sqrt(s*(s-side1)*(s-side2)*(s-side3))
print("Area of triangle is", area)
print("Perimeter of triangle is", 2*s)'''
# Write a program to compute simple interest of given principal amount.
'''principle = float(input("Enter principle amount "))
rate = float(input("Enter rate of interest "))
time = float(input("Enter time in years "))
interest = (principle * rate * time) / 100
print("Simple interest is", interest)'''
# input two numbers .. add both if 1st one is bigger ... subtract if 1st one is smaller
'''num1 = int(input("Enter First Number :"))
num2 = int(input("Enter Second Number :"))
if num1 > num2:
    print("Resultant is:", num1+num2)
else:
    print("Resultant is:", num2-num1)'''
# factorial
n = int(input("Enter a positive integer: "))
fact = 1
for i in range(1, n+1):
    fact = fact * i
    print("Factorial of ", n , "is ", fact)
    +
