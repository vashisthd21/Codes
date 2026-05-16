# name = list()
# print(type(name))
class Book:
    def __init__(self, title, author, isbn, total_copies):
        self.title = title
        self.author = author
        self.isbn = isbn
        self.total_copies = total_copies
        self.available_copies = total_copies
    
    def borrow(self):
        if self.available_copies > 0:
            self.available_copies -= 1
            print(f"Book '{self.title}' borrowed successfully.")
        else:
            print("Sorry, this book is currently not available.")
    
    def return_book(self):
        self.available_copies += 1
        print(f"Book '{self.title}' returned successfully.")


class Member:
    def __init__(self, name, member_id):
        self.name = name
        self.member_id = member_id
        self.books_borrowed = []
    
    def borrow_book(self, book):
        if len(self.books_borrowed) < 3:
            self.books_borrowed.append(book)
            print(f"Book '{book.title}' borrowed by {self.name}.")
            book.borrow()
        else:
            print("Sorry, you have already borrowed the maximum number of books.")
    
    def return_book(self, book):
        if book in self.books_borrowed:
            self.books_borrowed.remove(book)
            print(f"Book '{book.title}' returned by {self.name}.")
            book.return_book()
        else:
            print("You have not borrowed this book.")


class Library:
    def __init__(self):
        self.books = []
        self.members = []
    
    def add_book(self, book):
        self.books.append(book)
        print(f"Book '{book.title}' added to the library.")
    
    def remove_book(self, book):
        if book in self.books:
            self.books.remove(book)
            print(f"Book '{book.title}' removed from the library.")
        else:
            print("Book not found in the library.")
    
    def add_member(self, member):
        self.members.append(member)
        print(f"Member '{member.name}' added to the library.")
    
    def remove_member(self, member):
        if member in self.members:
            self.members.remove(member)
            print(f"Member '{member.name}' removed from the library.")
        else:
            print("Member not found in the library.")
    
    def search_book(self, title):
        for book in self.books:
            if book.title == title:
                return book
        return None
    
    def search_member(self, name):
        for member in self.members:
            if member.name == name:
                return member
        return None
# Creating Library
library = Library()

# Adding Books
book1 = Book("Python Programming", "Guido van Rossum", "9781449355739", 5)
book2 = Book("Clean Code", "Robert C. Martin", "9780132350884", 3)
library.add_book(book1)
library.add_book(book2)

# Adding Members
member1 = Member("Alice", 101)
member2 = Member("Bob", 102)
library.add_member(member1)
library.add_member(member2)

# Borrowing and Returning Books
member1.borrow_book(book1)
member1.borrow_book(book2)
member1.return_book(book1)

# Searching for Books and Members
found_book = library.search_book("Clean Code")
if found_book:
    print("Book Found:", found_book.title)
else:
    print("Book not found.")

found_member = library.search_member("Bob")
if found_member:
    print("Member Found:", found_member.name)
else:
    print("Member not found.")
