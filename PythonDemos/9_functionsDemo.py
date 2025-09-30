def Add(a,b):
    print("Addition is:", a+b)

Add(10,20)

def Subtract(a,b):
    return a-b
result = Subtract(100,50)
print("Subtraction is:", result)


def strip_and_lowercase(original):
    modified = original.strip().lower()
    return modified
text = "   Hello Python   "
newtext = strip_and_lowercase(text)
print("Modified text:", newtext)

#required arguments
def SimpleInterest(p, r, t):
    return (p*r*t)/100
p = float(input("Enter principal amount: "))
r = float(input("Enter rate of interest: "))
t = float(input("Enter time in years: "))
si = SimpleInterest(p, r, t)
print("Simple Interest is:", si)


#default arguments
def create_person(name,age,job=None,salary=300):
    info={"person_name":name,"person_age":age,"person_salary":salary}

    if job is not None:
        info["person_job"]=job
    return info

person1=create_person("Krunal",30)
print(person1)
person2=create_person("John",25,"Developer",500)
print(person2)


#keyword arguments
def calculate_area(length, width):
    return length * width
area = calculate_area(10,5)
print("Area is:", area)
area2 = calculate_area(width=7, length=3)
print("Area2 is:", area2)


#variable length arguments
def mydata(*names):
    print("Type of names:", type(names))
    for name in names:
        print(name)

mydata("John")
mydata("Krunal","John","Smith","Jennie")
mydata()
mydata(True)
mydata([10,20],[30,40])