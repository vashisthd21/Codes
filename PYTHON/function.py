'''
def tri_recursion(k):
  if(k > 0):
    result = k + tri_recursion(k - 1)
    #print(result)
    return result
  else:
    result = 0
  return result

#print("\n\nRecursion Example Results")
num = int(input("Enter value of n "))
sum = tri_recursion(num)
print("Sum is :" ,sum)
'''
'''
def no_return():
    pass
nonvoid()
'''
