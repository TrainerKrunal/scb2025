import numpy as np
import pandas as pd

d = {
    "A":[1,2,np.nan],
    "B":[5,np.nan,np.nan],
    "C":[1,2,3]
}
print(d)
df = pd.DataFrame(d)
print(df)

# drop rows with any NaN values
print(df.dropna())
print(df.dropna(axis=1)) # drop columns with any NaN values
print(df.dropna(thresh=2)) # drop rows with less than 2 non-NaN values
print(df.dropna(axis=1,thresh=2)) # drop columns with less than 2 non-NaN values


print(df.fillna("Null Values"))
print(df.fillna("Null Values",inplace=True)) # fill NaN values in place

print(df['A'].fillna(value = df['A'].mean()))

data = {'Company': ['GOOG', 'GOOG', 'MSFT', 'MSFT','FB', 'FB'],
        'Person': ['Anu','Adhin','Diya', 'Rek','Viha','Krish'],
        'Sales':[200, 120,340, 124, 350, 650]
       }
df = pd.DataFrame(data)
print(df)
 
company_group = df.groupby("Company")
print(company_group.sum())

print(company_group.sum().loc['FB'])
print(df.groupby("Company").count())
print(df.groupby("Company").max())

print(df.groupby("Company").min())

print(df.groupby("Company").describe())


dic1 ={'A':['A0','A1','A2'],
       'B': ['B0','B1','B2'],
       'index':['K0','K1','K2']
      }
dic2 = {'C':['C0','C1','C2'],
       'D': ['D0','D1','D2'],
       'index':['K0','K2','K3']
      }
left = pd.DataFrame(dic1)
right = pd.DataFrame(dic2)
print(left)
print(right)

print(pd.merge(left,right,how="inner",on="index"))
print(pd.merge(left,right,how="inner",on="index")["C"])

print(pd.merge(left,right,how="left", on="index"))
print(pd.merge(left,right,how="right", on="index"))


pd.concat([left,right])


df= pd.DataFrame({
    'col1':[1,2,3,4],
    'col2':[444,555,666,444],
    'col3':['abc','def','ghi','xyz']
})
print(df)
print(df["col2"].unique())
print(df['col2'].value_counts())
print(df.sort_values('col2'))
print(df.isnull())

def times2(x):
    return x*2
print(df['col1'].apply(times2))
print(df['col2'].apply(lambda x:x*2))

data = {
    'A' :['foo', 'foo', 'foo','bar','bar','bar'],
    'B' :['one','one','two','two','one','one'],
    'C' :['x','y','x','y','x','y'],
    'D' :[1,3,2,5,4,1]
}

df = pd.DataFrame(data)
print(df)

print(df.pivot_table(values='D', index=['A','B']))
