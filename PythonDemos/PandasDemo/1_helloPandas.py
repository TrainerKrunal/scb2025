import pandas as pd

ser = pd.Series(["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"])
print(ser)


# Create a list of integers to use as data for the Series.
data = [1,2,3,4,5]
# Create a list of strings to use as labels (index) for the Series.
label = ['Mon','Tues','Wed','Thurs','Fri']
# Create a pandas Series using the data and label lists.
ser1 = pd.Series(data,label)
# Display the created Series.
print(ser1)

#Series = (Data, Label)

series1 = pd.Series([5,12,23,14],["Mon","Tues","Wed","Thurs"])
print(series1)
series2 = pd.Series([7,11,5,8],["Mon","Tues","Wed","Thurs"])
print(series2)

#Arithmetic operations on Series
series3 = series1 + series2
print(series3)
print(type(series3))

list1=["welcome","to","pandas","tutorial"]
labels1=["a","b","c","d"]
df1 = pd.DataFrame(list1,labels1)
print(df1)

# Create data frames from a dictionary
index1 = ['Emp1','Emp2','Emp3','Emp4','Emp5','Emp6','Emp7','Emp8']  # List of custom index labels
# Dictionary containing employee data with columns: Name, Age, Location, Department, Salary
data = {'Name':['Anu','Anshu','Adhish','Anup','Adhin','Adhira','Adara','Adhi'],
       'Age':[37,43,28,31,28,51,53,39],
       'Location':['Chennai','Bangalore','Bangalore','Bangalore','Chennai','Bangalore','Chennai','Chennai'],
       'Department':['HR','Testing','Training','HR','HR','Dev','Testing','Testing'],
       'Salary':[40000,29000,42000,38000,27000,33000,35000,41000]}
# Create a DataFrame from the dictionary, using index1 as the index
df = pd.DataFrame(data,index1)
print(df)  # Print the DataFrame to show its contents
print(type(df))  # Print the type of the DataFrame (should be pandas.DataFrame)

#Read CSV File 
df1  = pd.read_csv("./PandasDemo/NewEmp.csv")
print(df1)
print(type(df1))

#Read Excel File
df2 = pd.read_excel("./PandasDemo/Default_Bank.xlsx")
print(df2)

print(df1.head(3)) # print first 3 rows
print(df1.tail(2)) # print last 2 rows

print(df.head())
print(df.tail())
print(df.info()) # Summary of the DataFrame
print(df.describe()) # Statistical summary of the DataFrame
print(df.columns) # print column names

print(df[['Age','Salary']]) # print specific columns

print(df.rename(columns={'Salary':'BasicSalary','Department':'Dept'}))
print(df)
print(df.rename(columns={'Salary':'BasicSalary','Department':'Dept'},inplace=True)) # to make changes in original df
print(df)

df2 = df[["Name","Dept","Age","Location","BasicSalary"]]
print(df2)
df2["HRA"]=0.3*df2["BasicSalary"] # add new column
print(df2)

print(df2.loc["Emp3"]) # print row with index label 'Emp3'
print(df2.loc[["Emp2","Emp5"]]) # print rows with index labels 'Emp2' and 'Emp5'

#iloc - index location
print(df2.iloc[3]) # print 4th row (index starts from 0)
print(df2.iloc[[1,4]]) # print 2nd and 5th rows
print(df2.iloc[[1,4],[2,4]])

print(df2[(df2.Age>30)&(df2.BasicSalary>=40000)])
print(df2[df2.Location.isin(['Chennai'])])
print(df2[(df2.Age >=35)& (df2.Dept == 'HR')])
print(df2[(df2.Dept == 'Testing')][['BasicSalary','HRA']].mean())
print(df2[(df2.Age>=35)][['BasicSalary']].max())
df2.drop("HRA",axis=1,inplace=True) # drop column
print(df2)

