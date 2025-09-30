a = 100
b = 1000
if a > b:
    print("a is greater than b")
elif a == b:
    print("a is equal to b")
else:
    print("b is greater than a")

print("Done")


number1 = input("Enter first number:")
print(number1)
print(type(number1))

number2 = int(input("Enter first number:"))
print(number2)
print(type(number2))

number3 = eval(input("Enter first number:"))
print(number3)


value1 = int(input("Enter first number:"))
if value1 % 2 == 0:
    print("Even Number")
else:
    print("Odd Number")