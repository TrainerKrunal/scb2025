
# import necessary libraries
import pandas as pd  # For data manipulation and analysis
import numpy as np  # For numerical operations
import matplotlib.pyplot as plt  # For data visualization
import seaborn as sns  # For statistical data visualization
from sklearn.preprocessing import StandardScaler  # For feature scaling
from sklearn.decomposition import PCA  # For dimensionality reduction
from sklearn.cluster import KMeans,AgglomerativeClustering,DBSCAN  # For clustering algorithms
import warnings  # For handling warnings
warnings.filterwarnings('ignore')  # Ignore warning messages

# import the dataset
creditcard_df = pd.read_csv("./ClusteringDemo/CustomerData.csv")  # Load the dataset into a DataFrame
creditcard_df.head()  # Display the first 5 rows of the DataFrame

print(creditcard_df.shape)  # Show the number of rows and columns in the DataFrame
# information about the data
print(creditcard_df.info())  # Display summary information about the DataFrame

# check for null value using heatmap
sns.heatmap(creditcard_df.isnull(),yticklabels=False,cbar=False,cmap="Blues")  # Visualize missing values in the DataFrame

plt.show()  # Show the heatmap
print(creditcard_df.isnull().sum())

# find all columns having missing values
missing_var = [var for var in creditcard_df.columns if creditcard_df[var].isnull().sum()>0]  # List columns with missing values
print(missing_var)  # Display columns with missing values

# see normal distribution of columns having null value
sns.set()  # Set the aesthetic style of the plots
for i,var in enumerate(missing_var):  # Loop through columns with missing values
  plt.subplot(1,2,i+1)  # Create subplots for each column
  sns.distplot(creditcard_df[var],bins=30,kde_kws={'linewidth':1})  # Plot the distribution of the column

  # fill mean value in place of missing values
creditcard_df["MINIMUM_PAYMENTS"] = creditcard_df["MINIMUM_PAYMENTS"].fillna(creditcard_df["MINIMUM_PAYMENTS"].mean())  # Fill missing values in 'MINIMUM_PAYMENTS' with the mean
creditcard_df["CREDIT_LIMIT"] = creditcard_df["CREDIT_LIMIT"].fillna(creditcard_df["CREDIT_LIMIT"].mean())  # Fill missing values in 'CREDIT_LIMIT' with the mean

# Again check for null values
print(creditcard_df.isnull().sum())  # Verify that missing values have been filled

# check duplicate entries in the dataset
print(creditcard_df.duplicated().sum())  # Count the number of duplicate rows in the DataFrame

# drop unnecessary columns
creditcard_df.drop(columns=["CUST_ID"],axis=1,inplace=True)  # Remove the 'CUST_ID' column from the DataFrame

print(creditcard_df.info())

# correlation matrix of DataFrame
plt.figure(figsize=(20,10))  # Set the figure size for the heatmap
corn=creditcard_df.corr()  # Compute the correlation matrix
sns.heatmap(corn,annot=True,cmap="BuPu",fmt='.2f')  # Plot the correlation matrix as a heatmap

plt.show()  # Show the heatmap

# scale the DataFrame
#PCA (Principal Component Analysis) is a technique used to reduce the dimensionality of data while preserving as much variance as possible.
scalar=StandardScaler()  # Create a StandardScaler object
creditcard_scaled_df = scalar.fit_transform(creditcard_df)  # Scale the features to have zero mean and unit variance
print(creditcard_scaled_df)  # Print the scaled data

# convert the DataFrame into 2D DataFrame for visualization
'''
PCA helps you summarize and visualize big datasets by focusing on what matters most!

'''
pca = PCA(n_components=2)  # Create a PCA object to reduce to 2 components
principal_comp = pca.fit_transform(creditcard_scaled_df)  # Apply PCA to the scaled data
pca_df = pd.DataFrame(data=principal_comp,columns=["pca1","pca2"])  # Create a DataFrame with the two principal components
pca_df.head()  # Display the first 5 rows of the PCA DataFrame

#pip install --upgrade threadpoolctl

'''
Inertia is a measure of how well the data points fit within their clusters in KMeans clustering.
'''
# find 'k' value by Elbow Method
inertia = []  # List to store inertia values for each k
range_val = range(2,8)  # Range of k values to try
for i in range_val:  # Loop through each k value
    kmean = KMeans(n_clusters=i)  # Create KMeans object with i clusters
    kmean.fit_predict(pd.DataFrame(creditcard_scaled_df))  # Fit and predict clusters
    inertia.append(kmean.inertia_)  # Append inertia value to the list
plt.plot(range_val,inertia,'bx-')  # Plot inertia vs k
plt.xlabel('Values of K')  # X-axis label
plt.ylabel('Inertia')  # Y-axis label
plt.title('The Elbow Method using Inertia')  # Plot title
plt.show()  # Display the plot

# apply kmeans algorithm
kmeans_model=KMeans(4)  # Create KMeans object with 4 clusters
kmeans_model.fit(creditcard_scaled_df)  # Fit the model to the scaled data
pca_df_kmeans= pd.concat([pca_df,pd.DataFrame({'cluster':kmeans_model.labels_})],axis=1)  # Add cluster labels to PCA DataFrame
# visualize the clustered dataframe
# Scatter Plot
plt.figure(figsize=(8,8))  # Set figure size for the plot
#palette=['dodgerblue','red','green','blue','black','pink','gray','purple','coolwarm']
ax=sns.scatterplot(x="pca1",y="pca2",hue="cluster",data=pca_df_kmeans,palette=['red','green','blue','black'])  # Plot clusters with different colors
plt.title("Clustering using K-Means Algorithm")  # Set plot title
plt.show()  # Display the plot

print(kmeans_model.cluster_centers_)  # Show the coordinates of cluster centers in the scaled feature space

print(kmeans_model.labels_ )

centers=pca.transform(kmeans_model.cluster_centers_)  # Transform cluster centers to PCA space
# reduced centers
print(centers)  # Show the cluster centers in the reduced 2D PCA space

print(pca_df_kmeans['cluster'].value_counts()) # Count the number of points in each cluster

print(pca_df_kmeans.head(20))  # Display the first 20 rows of the clustered PCA DataFrame



# -------------------------------------------------------------
# Simple Steps of Clustering Demo (for Beginners)
# -------------------------------------------------------------
# 1. Load customer data from a CSV file using pandas.
# 2. Clean the data: fill missing values and remove unnecessary columns.
# 3. Scale the features so all numbers are on a similar scale.
# 4. Use PCA to reduce the data to 2 dimensions for easy visualization.
# 5. Try different clustering algorithms (KMeans, Agglomerative, DBSCAN) to group similar customers.
# 6. Visualize the clusters using scatter plots.
# 7. Compare how each algorithm groups the data.
#
# In short: We let the computer find groups of similar customers, so we can understand patterns in the data!
