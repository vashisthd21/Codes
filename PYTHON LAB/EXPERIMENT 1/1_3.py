def compare3num(a,b,c):
    if(a>b and a>c):
        print(a,"is largest among them ")
    elif(b>a and b>c):
        print(b,"is largest among them ")
    else:
        print(c,"is largest among them ")

    # if(a>b):
    #     if(a>c):
    #         print(a,"is largest among them")
    #     else:
    #         print(c,"is largest among them")
    # elif(a>c):
    #     if(a>b):
    #         print(a,"is largest among them")
    #     else:
    #         print(b,"is largest among them")
    # elif(b>c):
    #     if(b>a):
    #         print(b,"is largest among them")
    #     else:
    #         print(a,"is largest among them")

num1 = int(input("Enter 1st Number : "))
num2 = int(input("Enter 2nd Number : "))
num3 = int(input("Enter 3rd Number : "))
compare3num(num1,num2,num3)