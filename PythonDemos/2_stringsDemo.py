str1="Standard Chartered Bank"
print(str1)
print(type(str1))

newstring = '''Hello
Python
You 
Are
Dynamic!'''
print(newstring)
print(type(newstring)) #type of string
print(len(newstring)) #length of string

name="krunal"
age=18
company="SCB"
#print(name + " is " + age + " years old.") 
print(name + " is " + str(age) + " years old.")  #type casting
print(name, "is", age, "years old.")  #using comma

#string.format()
print("{0} is {1} years old! My comapany name is {2}".format(name,age,company))

#indexing
print(str1[5])
print(str1[-1])

#slicing : [start: stop : step]
#start value is always included
#stop value is always excluded - we take one character less than stop value
#step is like jump, default step is 1
print(str1[0:8])
print(str1[0:5])
print(str1[0:5:1])
print(str1[0:10:2])
print(str1[:10])
print(str1[5:])
print(str1[::])
print(str1[::-1]) 

#upper,lower,title
print(str1.upper())
print(str1.lower()) 
print(str1.title())

#split() : splits the string
newlist=str1.split() #split() without any argument splits by space
print(newlist)
print(type(newlist))

#split(args)
mybinraydata="0101,1011,1100,1111"
newlist2=mybinraydata.split(",") #split() with argument splits by that argument
print(newlist2)

#strip() : removes characters from the string
mystring="     Hello Python     "
print(mystring)
print(mystring.strip()) #removes spaces from both sides

mystring2="@@Hello @Python@@@"
print(mystring2)
print(mystring2.strip("@")) #removes @ from both sides

#replace() : replaces a character or substring with another character or substring
mystring3 = "Python is my favorite language"
print(mystring3)
print(mystring3.replace("Python", "Java"))

