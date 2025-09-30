Days={"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"}
print(Days)
print(type(Days))

for item in Days:
    print(item)

empty_set=set()
empty_set.add(1)
empty_set.add(2)
print(empty_set)

numbers={25,234,553,456}
numbers.discard(53) #if item not found, it does not raise error
numbers.remove(456) #if item not found, it raises error
print(numbers)
numbers.add(25)
print(len(numbers))

emps=["Krunal","Amit","Sonal","Krunal"]
emps_set=set(emps) #removes duplicates
print(emps)

odd_numbers=[1,3,5,7,9]
numbers.update(odd_numbers) #adds multiple items to set
print(numbers)

print(numbers.pop()) #removes and returns an arbitrary item
print(numbers)
n1 = numbers.copy()
print(n1)
numbers.clear()
print(numbers)