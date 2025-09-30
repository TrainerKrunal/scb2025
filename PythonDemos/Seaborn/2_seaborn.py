import seaborn as sns
import matplotlib.pyplot as plt
import pandas as pd

tips = sns.load_dataset('tips') #builtin dataset
print(tips.head(10))
#flights = sns.load_dataset('flights') #builtin dataset
flights = pd.read_csv('./Seaborn/flights.csv')
print(flights.head(10))

fp = flights.pivot_table(index='month',columns='year',values='passengers')
print(fp)
 
 
#sns.heatmap(fp,cmap='magma',linecolor='white',linewidth=1)
sns.clustermap(fp,cmap='magma',standard_scale=1)
plt.show()