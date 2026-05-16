#with argument,with return type
def fact(num):
    if num==1 or num==0:
        return 1
    elif  num<0: 
        return 0
    else:
        return num *fact(num-1)
num=int(input("\nEnter a number to calculate its factorial:"))
res=fact(num)
if(res==0):
    print("Please enter a positive integer:")
else:
    print("\nThe factorial of",num,"is:",res)
print("\n")



#with argument,without return type
x=int(input("Enter a number to check whether it is even or odd:"))
def evenOdd(x):
    if x<=0:
        print("Please enter a positive integer.")
    elif (x % 2 == 0):
        print("even")
    else:
        print("odd")
evenOdd(x)
print("\n")



#without argument,with return type
def evenOdd():
    a=int(input("Enter a number to check if it is +ve,-ve or zero:"))
    if a>0:
        return 1
    elif a<0:
        return -1
    else:
        return 0
res=evenOdd()
if res==1:
    print("Entered number is positive.")
if res==-1:
    print("Entered number is negative.")
if res==0:
    print("Entered number is zero.")
print("\n")



#without argument,without return type
def evenOdd():
    a=int(input("Enter a number to check if it is +ve,_ve or zero:"))
    if a>0:
        print(f"{a} is positive.")
    elif a<0:
        print(f"{a} is negative.")
    else:
        print(f"{a} is zero.")
evenOdd()
print("\n")