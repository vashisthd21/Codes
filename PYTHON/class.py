class ShoppingCart():
    def __init__(self):
        self.dict_cart = {}
    def addItems(self,name,price):
        self.dict_cart[name] = price
    def removeItem(self,name):
        self.dict_cart.remove(name)
    def display(self):
        print(self.dict_cart)
    
cart1 = ShoppingCart()
cart1.addItems("Mango",100)
cart1.addItems("Banana",80)
cart1.addItems("Grapes",140)
cart1.display()
choice = 0
while(choice!=4):
    choice = int(input("1.Add Items\n2.Remove Item\n3.Display Cart\n4.Exit\nEnter your choice : "))
    if(choice == 1):
        name = input("Enter name of Item : ")
        price = int(input("Enter the price of Item : "))
        cart1.addItems(name,price)
        
    elif(choice == 2):
        name = input("Enter the name of item you want to remove : ")
        cart1.removeItem(name)

    elif(choice == 3):
        cart1.display()
    elif(choice == 4):
        break
    else:
        print("Wrong Input try Again\n")
        continue