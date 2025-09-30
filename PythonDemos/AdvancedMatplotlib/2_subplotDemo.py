import matplotlib.pyplot as plt

import numpy as np

x = np.linspace(0,5,11)
y=x**2
print(y)
plt.subplot(1,3,1) #row, col, index : first subplot here
plt.xlabel('X Axis')

#plt.plot(x,y,'r')
plt.plot(x,y,'r*')
plt.ylabel('Y Axis')
plt.subplot(1,3,2) #second subplot here
plt.plot(x,y,'b')
plt.subplot(1,3,3) #index 3 : third subplot here
plt.plot(y,x,'r')
plt.show()

'''
fig = plt.figure()
axes= fig.add_axes([0.1,0.1,0.8,0.8]) #left,bottom,width,height
axes.plot(x,y,'r')
axes.set_xlabel('X Axis')
axes.set_ylabel('Y Axis')
axes.set_title('Title')
plt.show()
'''

'''
fig = plt.figure(figsize=(4,2)) #width,height inches
axes1= fig.add_axes([0.1,0.1,0.8,0.8]) #left,bottom,width,height
axes2= fig.add_axes([0.2,0.5,0.4,0.3])
axes1.plot(x,y,'r')
axes2.plot(y,x,'b')
axes1.set_xlabel('X Axis')
axes1.set_ylabel('Y Axis')
axes1.set_title('Demo Graph using Matplotlib')
axes2.set_xlabel('X Axis')
axes2.set_ylabel('Y Axis')
axes2.set_title('Inset Graph')
fig.savefig('mygraph1.png',dpi=200)
plt.show()


'''

fig=plt.figure()
axes= fig.add_axes([0,0,1,1]) #left,bottom,width,height
axes.plot(x,y,color='r',linewidth=2,linestyle='--',marker='o',markersize=20,markerfacecolor='yellow',markeredgewidth=3,markeredgecolor='black')
axes.set_xlabel('X Axis')
axes.set_ylabel('Y Axis')
axes.set_title('Title')
axes.grid(color='blue',alpha=0.5,linestyle='--')
plt.show()
