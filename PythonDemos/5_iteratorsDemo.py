#while, for

i=1
while i<=5:
    print(i)
    i=i+1

    
#for loop
#for variable in iterable:
#    statements

for item in "Python":
    print(item.upper())


#range(start, stop, step)
#start is inclusive
#stop is exclusive
#step is by default 1

for i in range(1,6):
    print(i**2)

for value in range(1,11):
    print(value*2)

for i in range(10,0,-1):
    if i == 4:
        break #terminates the loop
    elif i == 9:
        continue #skips the current iteration and continues with next iteration
    print(i)

