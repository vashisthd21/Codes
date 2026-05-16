n = int(input("Enter no. of students : "))
name = []
CPGA = []
for x in range(0,n):
    nameStu = str(input("Enter name of student "))
    CPGAstu = float(input("Enter CPGA of student : "))
    name.append(nameStu)
    CPGA.append(CPGAstu)
Final_list = list(zip(name,CPGA))
for x in range(0,n):
    print(Final_list[x])
def last(n):
    return n[m]
def sort(tuples):
    return sorted(tuples,key = last)

m=1
print("Sorted : ")
print(sort(Final_list))