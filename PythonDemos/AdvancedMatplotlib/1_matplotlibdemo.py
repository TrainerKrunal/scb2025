import matplotlib.pyplot as plt

import numpy as np

x = np.linspace(0,5,11)
y=x**2
print(y)
plt.xlabel('X Axis')
plt.ylabel('Y Axis')
#plt.plot(x,y,'r')
plt.plot(x,y,'r*')
plt.show()