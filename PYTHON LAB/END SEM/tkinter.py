# import tkinter as tk
# root = tk.Tk()

# root.mainloop()
from tkinter import *
import tkinter as tk
from tkinter import messagebox

def submit():
    name = name_entry.get()
    age = age_entry.get()
    messagebox.showinfo("Submission", f"Name: {name}\nAge: {age}")

root = tk.Tk()
root.title("Simple GUI")

# Creating a frame for the main content
main_frame = tk.Frame(root, padx=20, pady=20)
main_frame.pack()

# Labels
name_label = tk.Label(main_frame, text="Name:")
name_label.grid(row=0, column=0, padx=5, pady=5, sticky="e")

age_label = tk.Label(main_frame, text="Age:")
age_label.grid(row=1, column=0, padx=5, pady=5, sticky="e")

# Entry fields
name_entry = tk.Entry(main_frame, width=30)
name_entry.grid(row=0, column=1, padx=5, pady=5)

age_entry = tk.Entry(main_frame, width=30)
age_entry.grid(row=1, column=1, padx=5, pady=5)

# Submit button
submit_button = tk.Button(main_frame, text="Submit", command=submit)
submit_button.grid(row=2, column=0, columnspan=2, pady=10)

# Nested frame for additional content
nested_frame = tk.Frame(main_frame, bd=2, relief=tk.GROOVE)
nested_frame.grid(row=3, column=0, columnspan=2, pady=10)

# Additional label
additional_label = tk.Label(nested_frame, text="Additional Content", font=("Helvetica", 12), fg="blue")
additional_label.pack(padx=10, pady=5)

# Dialog button
def show_dialog():
    messagebox.showinfo("Dialog", "This is a dialog box.")

dialog_button = tk.Button(nested_frame, text="Show Dialog", command=show_dialog)
dialog_button.pack(padx=10, pady=5)

root.mainloop()
