import time 
currentTime = time.time()

totalSeconds = int(currentTime)

currentSecond = totalSeconds % 60

totalMinute = totalSeconds // 60

currentMinute = totalMinute % 60

totalHours = totalMinute // 60

currentHour = totalHours % 24
print("Current time is",currentHour,":",currentMinute,":",currentSecond,"GMT")
