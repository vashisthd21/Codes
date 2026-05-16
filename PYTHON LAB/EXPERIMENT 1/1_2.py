def check_pos_neg(a):
    if(a>0):
        print(a,"is a positive number")
    elif(a==0):
        print(a,"is neither positive nor negative")
    else:
        print(a,"is a negative number")

num = int(input("Enter the number you want to check +ve/-ve :"))
check_pos_neg(num)