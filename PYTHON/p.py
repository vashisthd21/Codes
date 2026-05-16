# import datetime

# # Get the current date and time
# current_date_time = datetime.datetime.now()

# # Get the day of the week, month, day, time, and year
# day_of_week = current_date_time.strftime("%a")
# month = current_date_time.strftime("%b")
# day = current_date_time.day
# time = current_date_time.strftime("%H:%M:%S")
# year = current_date_time.year

# # Print the current date and time in the specified format
# print(f"{day_of_week} {month} {day} {time} IST {year}")
import time
print(time.strftime("%c %Z"))