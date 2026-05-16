class Parrot:

    def __init__(self,name,age):
        self.name = name
        self.age = age

parrot1 = Parrot("Mithu",5)
parrot2 = Parrot("Golu",4)

# Accessing and assigning values to instance attributes
parrot1.name = "Charlie"
parrot1.age = 4

parrot2.name = "Kiwi"
parrot2.age = 2

print("Parrot 1:", parrot1.name, "is", parrot1.age, "years old.")

print("Parrot 2:", parrot2.name, "is", parrot2.age, "years old.")