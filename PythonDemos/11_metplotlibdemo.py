import matplotlib.pyplot as plt #importing pyplot module from matplotlib library
#import matplotlib.style as style #importing style module from matplotlib library

#style.use('ggplot') #using ggplot style for the graph

x=[1,2,3,4] #x-axis values
y=[1,4,9,16] #y-axis values

x1=[5,6,7,8] #x-axis values for second line
y1=[25,36,49,64] #y-axis values for second line

plt.title("Squared Numbers")

plt.xlabel("X Axis") #label for x-axis
plt.ylabel("Y Axis") #label for y-axis

#plt.plot(x,y,linewidth=5,label="First Set",color='b') #plotting the x and y values on a line graph
#plt.plot(x1,y1,linewidth=3,label="Second Set",color='g') #plotting the x1 and y1 values on a line graph
plt.bar(x,y,label="First Set",color='b') #plotting the x and y values on a bar graph
plt.bar(x1,y1,label="Second Set",color='g') #plotting the x1 and y1 values on a bar graph
plt.legend() #displaying the legend
plt.show() #displaying the graph