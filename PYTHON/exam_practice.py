# class Person:
#     def __init__(self, name, age):
#         self.name = name
#         self.age = age

#     def introduce(self):
#         print(f"My name is {self.name} and I am {self.age} years old.")

# # Creating objects (instances) of the Person class
# person1 = Person("Deepak",20)
# person2 = Person("Radhika",19)
# person1.age = int(input("Enter the age of " + person1.name +  ": "))

# person2.age = int(input("Enter the age of " + person2.name +  ": "))
# # Accessing attributes and calling methods
# print(person1.name)  # Output: Alice
# print(person2.age)   # Output: 25

# person1.introduce()  # Output: My name is Alice and I am 30 years old.
# person2.introduce()  # Output: My name is Bob and I am 25 years old.



# class Animal:
#     def __init__(self, name):
#         self.name = name

#     def speak(self):
#         print("An animal speaks.")

# class Dog(Animal):  # Dog class inherits from Animal class
#     def bark(self):
#         print("Woof!")

# class Cat(Animal):  # Cat class inherits from Animal class
#     def speak(self):  # Override the speak method
#         print("Meow!")

# # Create instances of the subclasses
# dog = Dog("Buddy")
# cat = Cat("Whiskers")

# # Access inherited attributes and methods
# print(dog.name)  # Output: Buddy
# dog.speak()      # Output: An animal speaks.
# dog.bark()       # Output: Woof!

# print(cat.name)  # Output: Whiskers
# cat.speak()      # Output: Meow!


# class Animal:
#     def speak(self):
#         pass  # This method will be overridden by subclasses

# class Dog(Animal):
#     def speak(self):
#         return "Woof!"

# class Cat(Animal):
#     def speak(self):
#         return "Meow!"

# class Duck:
#     def speak(self):
#         return "Quack!"

# # Function that accepts objects of any class with a speak() method
# def make_sound(animal):
#     return animal.speak()

# # Create instances of different classes
# dog = Dog()
# cat = Cat()
# duck = Duck()

# # Call the make_sound function with objects of different classes
# print(make_sound(dog))   # Output: Woof!
# print(make_sound(cat))   # Output: Meow!
# print(make_sound(duck))  # Output: Quack!

# class Point:
#     def __init__(self, x, y):
#         self.x = x
#         self.y = y

#     def __eq__(self, other):
#         return self.x == other.x and self.y == other.y

#     def __str__(self):
#         return f"({self.x}, {self.y})"

# # Create two Point objects
# p1 = Point(2, 3)
# p2 = Point(2, 4)
# p3 = Point(4, 5)

# # Testing equality
# print(p1 == p2)  # Output: True
# print(p1 == p3)  # Output: False

# # String representation
# print(str(p1))   # Output: (2, 3)


try:
    # Code that might raise an exception
    x = 100 / 0  # This will raise a ZeroDivisionError
except ZeroDivisionError:
    # Handle the specific exception
    print("Error: Division by zero!")
except Exception as e:
    # Handle other exceptions
    print(f"An error occurred: {e}")
finally:
    # Optional cleanup code
    print("Finally block executed.")
