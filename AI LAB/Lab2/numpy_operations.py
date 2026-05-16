import numpy as np

arr = np.array([1, 2, 3, 4])
print("1. Array:", arr)

zeros = np.zeros((2, 3))
print("\n2. Zeros:\n", zeros)

ones = np.ones((3, 2))
print("\n3. Ones:\n", ones)

identity = np.eye(3)
print("\n4. Identity matrix:\n", identity)

range_arr = np.arange(10, 20, 2)
print("\n5. Arange:", range_arr)

lin = np.linspace(0, 1, 5)
print("\n6. Linspace:", lin)

reshaped = arr.reshape(2, 2)
print("\n7. Reshaped array:\n", reshaped)

flattened = reshaped.flatten()
print("\n8. Flattened:", flattened)

print("\n9. Max:", np.max(arr))
print("10. Min:", np.min(arr))
print("11. Mean:", np.mean(arr))
print("12. Median:", np.median(arr))
print("13. Std Dev:", np.std(arr))

print("14. Add:", np.add(arr, [10, 10, 10, 10]))
print("15. Multiply:", np.multiply(arr, 2))

vec1 = np.array([1, 2])
vec2 = np.array([3, 4])
print("16. Dot product:", np.dot(vec1, vec2))

matrix = np.array([[1, 2], [3, 4]])
print("17. Transpose:\n", matrix.T)

matrix2 = np.array([[1, 2], [3, 4]])
inv = np.linalg.inv(matrix2)
print("18. Inverse:\n", inv)

mat3 = np.array([[1, 2, 3], [4, 5, 6]])
print("19. Sum (axis=0):", np.sum(mat3, axis=0))

unsorted = np.array([3, 1, 4, 2])
print("20. Sorted:", np.sort(unsorted))
