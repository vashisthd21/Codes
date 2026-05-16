import random

data = [random.randint(10, 200) for _ in range(200)]

def calculate_mean(data):
    total = 0
    for num in data:
        total += num
    return total / len(data)

def calculate_median(data):
    sorted_data = sorted(data)
    mid = len(sorted_data) // 2
    if len(sorted_data) % 2 == 0:
        return (sorted_data[mid - 1] + sorted_data[mid]) / 2
    else:
        return sorted_data[mid]
    
def calculate_mode(data):
    frequency = {}
    for num in data:
        if num in frequency:
            frequency[num] += 1
        else:
            frequency[num] = 1
    mode = max(frequency, key=frequency.get)
    return mode

mean_value = calculate_mean(data)
median_value = calculate_median(data)
mode_value = calculate_mode(data)

print("Randomly Generated Data :", data)
print(f"Mean: {mean_value}")
print(f"Median: {median_value}")
print(f"Mode: {mode_value}")
