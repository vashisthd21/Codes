class IntegerToRoman:
    def int_to_roman(self, num):
        value = [ 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1]
        symbol = ["M", "CM", "D", "CD","C", "XC", "L", "XL","X", "IX", "V", "IV","I"]
        i = 0
        roman_num = ''
        while num > 0:
            for _ in range(num // value[i]):
                # _ indicates variable doesn't matter from a conventional standpoint
                roman_num += symbol[i]
                num -= value[i]
            i += 1
        return roman_num
number = int(input("Enter value of Integer : "))
converter = IntegerToRoman()
result = converter.int_to_roman(number)
print(number , "in Roman is written as : ",result)  