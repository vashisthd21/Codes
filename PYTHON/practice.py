x= int(input("Enter 1st number \n"))
y= int(input("Enter 2nd number \n"))
a= int(input("Enter 3rd number \n"))
b= int(input("Enter 4th number \n"))
if(x>y):
    if(x>a):
        if(x>b):
            print(f"{x} is greatest.")
        else:
            print(f"{b} is greatest.")  
if(a>y):
    if(a>x):
        if(a>b):
            print(f"{a} is greatest.")
        else:
            print(f"{b} is greatest.")  
if(y>x):
    if(y>a):
        if(y>b):
            print(f"{y} is greatest.")
        else:
            print(f"{b} is greatest.")              