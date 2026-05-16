class PowerCalculation:
    def power(self, x, n):
        if n == 0:
            return 1
        elif n < 0:
            return 1 / self.power(x, -n)
        elif n % 2 == 0:
            return self.power(x*x, n//2)
        else:
            return x * self.power(x*x, (n-1)//2)

calculator = PowerCalculation()
x = int(input("Enter value of x : "))
n = int(input("Enter value of power : "))
result = calculator.power(x, n)  
print(x , "raise to power" , n , "is :" , result) 
