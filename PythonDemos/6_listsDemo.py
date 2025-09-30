mylist=[]
print(mylist)
print(type(mylist))

list_of_numbers=[1,2,3,4,5]
print(list_of_numbers)
list_of_misc=["apple",34,45.67,True,34+45j]
print(list_of_misc)

intSeq=list(range(1,11))
print(intSeq)

intSeq[1]=111
print(intSeq)

#arithmetic operations on lists is not possible directly
print(intSeq*2)

for item in intSeq:
    print(item*2)

#deletes item based on index
del intSeq[3] #delete item at index 3
print(intSeq)

languages=["python","java","c++","javascript"]
if "java" in languages:
    languages.remove("java") #removes item by value
    print("Java removed")
print(languages)

if "ruby" not in languages:
    languages.append("ruby") #append adds item at the end of list
print(languages)

#insert() : adds item at the given index
languages.insert(1,"c#") #insert(index, item)
print(languages)

#if we try to add item at non-existent index, it works like append
languages.insert(10,"go")
print(languages)

numbers=[5,3,8,6,7,2,4,1]
numbers.sort() #sorts the list in ascending order
print(numbers)
numbers.sort(reverse=True) #sorts the list in descending order
print(numbers)

numbers = [5,3,8,6,7,2,4,1]
newnumbers=sorted(numbers) #sorted() returns a new sorted list
print(numbers,newnumbers)
newnumbers2=sorted(numbers,reverse=True)
print(numbers,newnumbers2)