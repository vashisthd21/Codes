class ShoppingCart():
    def __init__(self):
        self.dict = {}
    def add(self,name,price):
        self.dict[name] = price
    def remove(self,name):
        self.dict.pop(name)
    def display(self):
        print(self.dict)
Cart1 = ShoppingCart()
choice = 0
while(choice != 4):
    choice = int(input("Enter your choice :\n1.Add Items\n2.Remove any Item\n3.Display all items\n4.Exit\n"))
    match choice:
        case 1:
            name = input("Enter the name of item : ")
            price = float(input("Enter the price of Item : "))
            Cart1.add(name,price)
        case 2:
            name = input("Enter the name of item : ")
            Cart1.remove(name)
        case 3:
            Cart1.display()
        case 4:
            break