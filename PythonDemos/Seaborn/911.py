'''
# EDA Project

For this project we will be analyzing some 911 call data from Kaggle. The data contains the following fields: <br>

lat : String variable, Latitude <br>
lng: String variable, Longitude <br>
desc: String variable, Description of the Emergency Call <br>
zip: String variable, Zipcode <br>
title: String variable, Title <br>
timeStamp: String variable, YYYY-MM-DD HH:MM:SS <br>
twp: String variable, Township <br>
addr: String variable, Address <br>
e: String variable, Dummy variable (always 1) <br>

'''

from time import time
import numpy as np
import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns   

df = pd.read_csv('./Seaborn/911.csv')
print(df.info())
print(df.head(5))
print(df['zip'].value_counts().head(5))
print(df['twp'].value_counts().head(5))
print(len(df['title'].unique()))


temp = df['title'].iloc[0]
print(temp)
print(temp.split(':')[0])
 
df["reason"] = df["title"].apply(lambda title: title.split(':')[0])
print(df['reason'].head(5))
print(df['reason'].value_counts())
print(df['reason'].value_counts().head(1))

#sns.countplot(x='reason', data=df)
#plt.show()

print(type(df['timeStamp'].iloc[0]))
df['timeStamp'] = pd.to_datetime(df['timeStamp'])
print(type(df['timeStamp'].iloc[0]))
 
df['hour'] = df['timeStamp'].apply(lambda time:time.hour)
df['month'] = df['timeStamp'].apply(lambda time:time.month)
df['day of week'] = df['timeStamp'].apply(lambda time:time.dayofweek)
print(df.head(5))

dmap={0:'Mon',1:'Tue',2:'Wed',3:'Thu',4:'Fri',5:'Sat',6:'Sun'}
df['day of week'] = df['day of week'].map(dmap)
print(df['day of week'].head(5))


#sns.countplot(x='day of week',data=df)
#plt.show()
#sns.countplot(x='day of week',hue='reason',data=df)
#plt.show()


#sns.countplot(x='month',data=df,hue='reason')
#plt.legend(bbox_to_anchor=(1.05,1),loc=2,borderaxespad=0.)
#plt.show()


byMonth = df.groupby('month').count()
print(byMonth.head(5))
#byMonth["twp"].plot()
#plt.show()



df['Date'] = df['timeStamp'].apply (lambda t: t.date())
df.groupby('Date').count()['twp'].plot()
#plt.tight_layout()
#plt.show()


df[df['reason']=='Traffic'].groupby('Date').count()['twp'].plot()
plt.title('Traffic')
plt.tight_layout()
plt.show()

df[df['reason']=='Fire'].groupby('Date').count()['twp'].plot()
plt.title('Fire')
plt.tight_layout()
plt.show()

df[df['reason']=='EMS'].groupby('Date').count()['twp'].plot()
plt.title('EMS')
plt.tight_layout()  
plt.show()

dayHour = df.groupby(by=['day of week','hour']).count()['reason'].unstack()
print(dayHour.head(5))

plt.figure(figsize=(12,6))
sns.heatmap(dayHour,cmap='viridis')
plt.show()


dayMonth = df.groupby(by=['day of week','month']).count()['reason'].unstack()
print(dayMonth.head(5))
plt.figure(figsize=(12,6))
sns.heatmap(dayMonth)
plt.show()