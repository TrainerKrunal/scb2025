import seaborn as sns
import matplotlib.pyplot as plt
import pandas as pd
import numpy as np
#tips = sns.load_dataset('tips') #builtin dataset
tips = pd.read_excel('./Seaborn/tips.xlsx')
print(tips.head(10))
print(tips.info())

#distribution plot : show univariate observation : single variable
#how total price is distributed among the data set
#sns.displot(tips['total_bill'])
#sns.jointplot(x='total_bill',y='tip',data=tips,kind='kde') #kind can be reg, hex, scatter, kde
#pair plot : show pairwise relationship in a dataset across all numeric columns
#sns.pairplot(tips)
#sns.pairplot(tips,hue='sex') #hue for categorical columns
#sns.pairplot(tips,hue='sex',palette='coolwarm') #palette for color scheme
#sns.rugplot(tips['total_bill']) #draws a dash for each observation
#sns.barplot(x="sex",y="total_bill",data=tips)
#sns.countplot(x="day",data=tips)
#sns.boxplot(x="day",y="total_bill",data=tips,hue='smoker') #box and whisker plot
#sns.violinplot(x="day",y="total_bill",data=tips) #combination of boxplot and kde
#sns.stripplot(x="day",y="total_bill",data=tips,jitter=True) #jitter for better visualization
sns.swarmplot(x="day",y="total_bill",data=tips) #strip plot+ scatter plot+ violin plot
plt.show()

