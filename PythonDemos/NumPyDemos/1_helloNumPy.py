distance=[11,25,38,49] # list of distances in km 
time=[0.24,37,40,58] # list of times in minutes
#speed = distance/time # element-wise division
#print(speed) # speed in km/min

# element-wise operations is not possible with lists
#pip install numpy 
import numpy as np # import NumPy library
np_distance = np.array(distance) # convert list to NumPy array
np_time = np.array(time) # convert list to NumPy array
np_speed = np_distance/np_time # element-wise division
print(np_speed) # speed in km/min

