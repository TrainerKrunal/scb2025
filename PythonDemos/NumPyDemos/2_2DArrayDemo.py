import numpy as np  

list2d = [[1,2,3],[4,5,6],[7,8,9]] # list of lists
print(list2d)
np_array2d = np.array(list2d) # convert list of lists to 2D array
print(np_array2d) # print 2D array
print(np_array2d.shape) # print shape of 2D array
print(np_array2d.ndim) # print number of dimensions
print(np_array2d.size) # print number of elements
print(np_array2d.dtype) # print data type of 2D array
print(type(np_array2d)) # print type of 2D array

#Create 1D array
arr1 = np.array([1, 2, 3, 4, 5])
print(arr1)
print(arr1.shape)  # Output: (5,)
print(arr1.ndim)   # Output: 1
print(arr1.size)   # Output: 5
print(type(arr1))  # Output: <class 'numpy.ndarray'>

#create 2D array
arr2 = np.array([[1, 2, 3], [4, 5, 6]])
print(arr2)
print(arr2.shape)  # Output: (2, 3)
print(arr2.ndim)   # Output: 2
print(arr2.size)   # Output: 6
print(type(arr2))  # Output: <class 'numpy.ndarray'>

#created 3D array
arra3 = np.array([[[9,2,3],[4,5,6],[7,8,1]],[[1,2,3],[4,5,6],[7,8,9]]])
print(arra3)
print(arra3.shape)  # Output: (2, 3, 3)
print(arra3.ndim)   # Output: 3
print(arra3.size)   # Output: 18
print(type(arra3))  # Output: <class 'numpy.ndarray'>
print(arra3.dtype)  # Output: int64 (or int32 depending on the system)
print(arra3.itemsize)  # Output: size of each element in bytes (e.g., 8 for int64)

#using arange to create arrays
n1 = np.arange(10) # 1D array from 0 to 9
print(n1)
n2 = np.arange(2,11) # 1D array from 2 to 10
print(n2)
n3 = np.arange(2,21,2) # 1D array from 2 to 20 with step 2
print(n3)

#using linspace to create arrays
l1  = np.linspace(1,15,20) # creates 20 evenly spaced numbers beteween 1 and 15
print(l1)
l2=np.linspace(1,15,100)
print(l2)

#using random to create arrays
r1 = np.random.rand(3,4) # 1D array of 3*4 random numbers between 0 and 1
print(r1)
r2 = np.random.rand(3,5)
print(r2)
print(r2.ndim)
print(r2.shape)
r3 = np.random.randint(1,10,(4,5)) # 2D array of 4*5 random integers between 1 and 10
print(r3)

#creating array with specific number using full
s1 = np.full((3,4),7) # 2D array of 3*4 with all elements as 7
print(s1)

#zeros
z = np.zeros(10) # 1D array of 10 zeros
print(z)
z2 = np.zeros((3,4)) # 2D array of 3*4 zeros
print(z2)

#ones
o = np.ones(10) # 1D array of 10 ones
print(o)
o2 = np.ones((3,4)) # 2D array of 3*4 ones
print(o2)

o3 = o2+5 # add 5 to each element of o2
print(o3)

#eye() - identity matrix
e = np.eye(100) # 2D array of 100*100 with 1s on diagonal and 0s elsewhere
print(e)

#accsessing elements
array1 = np.array([[10,20,30,40,50],[12,13,17,21,33]])
print(array1)
print("1st row element of array1:",array1[0]) # 1st row
print("2nd row element of array1:",array1[1]) # 2nd row
print("1st column elements of array 1:", array1[:,0]) # 1st column
print("2nd column elements of array 1:", array1[:,1]) # 2nd column
print("1st and 2nd coloumn elements of array 1:",array1[:,0:2]) # 1st and 2nd column
print("2nd row elements of array1:",array1[1,1:3])


array2 = np.array([[10,20,30,40,50],[12,13,17,21,33]])
list2 = [2,3,4,65]
print(list2)
print(list2[3])
print(list2[1:3])
print(list2[0:3])
print(array2)
print(array2[1,:])

ap = np.arange(1,21)
print(ap)
print(ap.shape)
print(ap.reshape(10,2)) # reshape to 10 rows and 2 columns
print(ap.reshape(2,10)) # reshape to 2 rows and 10 columns

an = np.random.rand(3,4)
print(an)
print(an.shape)
print(an.reshape(4,3)) # reshape to 4 rows and 3 columns
print(an.resize(3,4)) # resize to 3 rows and 4 columns
print(an)
 
a1 = np.arange(1,11)
a2 = np.arange(11,21)
print(a1)
print(a2)
print("Addition:",a1+a2) # element-wise addition
print("Subtraction:",a2-a1) # element-wise subtraction
print("Multiplication:",a1*a2) # element-wise multiplication
print("Division:",a2/a1) # element-wise division
print("Exponentiation:",a1**2) # element-wise exponentiation

arr= np.array([[2,61,20,39],[49,38,10,71]])
score = arr > 25 # boolean array
print(score)
print(arr[score]) # elements greater than 25
print(type(score)) # type of score
print(type(arr[score])) # type of arr

agg = np.arange(11)                 # Creates an array with values from 0 to 10
print(np.max(agg))                  # Prints the maximum value
print(np.min(agg))                  # Prints the minimum value
print(np.sum(agg))                  # Prints the sum of all elements
print(len(agg))                     # Prints the number of elements
print(np.sqrt(agg))                 # Prints the square root of each element
print(np.std(agg))                  # Prints the standard deviation
print(np.mean(agg))                 # Prints the mean value
print(np.median(agg))               # Prints the median value
print(np.cos(agg))                  # Prints the cosine of each element
print(np.sin(agg))                  # Prints the sine of each element
print(np.tan(agg))                  # Prints the tangent of each element

ax1 = np.array([[2,4,6,8],[3,1,6,2],[4,7,2,6]])
print(ax1)
print("Sum of all elements:",np.sum(ax1)) # sum of all elements
print("Sum of each column:",np.sum(ax1,axis=0)) # sum of
print("Sum of each row:",np.sum(ax1,axis=1)) # sum of each row


s1 = np.array([[2,4,6,8],[3,1,6,2],[4,7,2,6]])   # First 3x4 array
s2 = np.array([[1,4,2,6],[4,1,5,3],[1,2,5,9]])   # Second 3x4 array
print(s1)                                        # Prints s1
print("Next Array")                             # Prints label
print(s2)                                        # Prints s2
print(np.hstack((s1,s2)))                        # Stacks arrays horizontally
print(np.vstack((s2,s1)))                        # Stacks arrays vertically


#To create a flattened array
arr5 = np.array([[3,4,8],[10,29,19]])   # Creates a 2x3 array
print(arr5)                             # Prints arr5
print(arr5.ndim)                        # Prints number of dimensions (should be 2)
arr1 = arr5.ravel()                     # Flattens arr5 to 1D array
print(arr1)                             # Prints flattened array
print(arr1.ndim)                        # Prints number of dimensions (should be 1)

x = np.arange(1,50,1)
print(np.sin(x))
print(np.cos(x))
print(np.tan(x))
print(np.log(x)) # natural log
print(np.log10(x)) # log base 10
print(np.exp(x)) # e^x


