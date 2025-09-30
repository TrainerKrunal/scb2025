f = open("data.txt","w")
f.write("First Line Here. \n")
f.write("Second Line Here. \n")
str_list=["Some more lines.\n","Fourth Line Here.\n"]
f.writelines(str_list)
f.close()

f = open("data.txt","r")
content = f.read() #reads entire file
print(content)

position = f.tell() #tells current position of file pointer
print(position)
f.seek(7)
data_line = f.readline() #reads one line
print(data_line)
f.close()

f = open("data.txt","r")
while True:
    data_lie = f.readline()
    print(data_lie,end="")
    if len(data_lie) == 0:
        break
f.close()

import os
os.rename("data.txt","newdata.txt") #renames the file

import shutil
shutil.copy("newdata.txt","copydata.txt") #copies the file
shutil.copy("newdata.txt","newfolder")
shutil.move("copydata.txt","newfolder") #moves the file
os.remove("newdata.txt") #deletes the file