empty_dict={}
print(empty_dict)
print(type(empty_dict))

userDetails={"name":"Krunal","age":30,"city":"Ahmedabad"}
print(userDetails)
print(type(userDetails))

userDetails["city"]="Mumbai" #update the value
print(userDetails)

userDetails["email"]="it.ktrivedi@hotmail.com" #add new key-value pair
print(userDetails)

'''
userDetails={}
for i in range(3):
    key=input("Enter key: ")
    value=input("Enter value: ")
    userDetails[key]=value
print(userDetails)
'''


print(userDetails.keys())  # keys() returns all the keys
print(userDetails.values()) # returns all the values

for key,value in userDetails.items(): # returns all key-value pairs
    print(key, " : ", value)

print(userDetails.get("name1","Not Found")) #returns value for the given key

del userDetails["email"]
print(userDetails)

userDetails.clear()
print(userDetails)