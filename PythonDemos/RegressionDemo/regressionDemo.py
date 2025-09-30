#
# Import pandas for data manipulation
import pandas as pd
 # Import math for mathematical functions, datetime for date/time operations
import math , datetime
 # Import numpy for numerical operations
import numpy as np
 # Import preprocessing and svm from scikit-learn for data scaling and support vector machine
from sklearn import preprocessing , svm 
 # Import LinearRegression for regression modeling
from sklearn.linear_model import LinearRegression
 # Import matplotlib for plotting
import matplotlib.pyplot as plt
 # Import style for plot styling
from matplotlib import style
 # Import seaborn for advanced data visualization
import seaborn as sns
 # Import warnings to manage warning messages
import warnings
 # Ignore all warnings
warnings.filterwarnings('ignore')
 # Set plot style to 'ggplot'
style.use('ggplot')

# Read Google stock data, set 'Date' as index and parse dates
df = pd.read_csv("./RegressionDemo/GOOG.csv",index_col='Date', parse_dates=True )
 #data frame

print(df.head())  # Print the first few rows of the dataframe
print(df.tail())  # Print the last few rows of the dataframe

# Select relevant columns
df = df[['Open', 'High', 'Low', 'Close', 'Volume']]
 # Calculate percentage difference between High and Close
df['HC_%'] = df['High'] - df['Close'] / df['Close'] *100 #average traded value
 # Calculate percentage change from Open to Close
df['%_change'] = df['Close'] - df['Open'] / df['Open'] *100 #volatility
print(df)  # Print the updated dataframe
print(df.info())  # Print dataframe information
print(df.describe())  # Print statistical summary of the dataframe  
print(df.columns)  # Print column names of the dataframe

# Select only relevant columns for modeling
df = df[['Close' , 'HC_%' , '%_change' , 'Volume']]
# Display the updated dataframe
print(df)
sns.pairplot(df)  # Create pairplot to visualize relationships between variables    
plt.show()  # Show the plot
print(df)

# Set the column to forecast
forecast_col = 'Close'

# Calculate number of days to forecast (1% of data length)
forecast_out = int(math.ceil(0.01 * len(df)))

# Print number of records to shift
print("The total records in data frame to be shifted", forecast_out)

# Print total number of records
print("The total records in the data frame",len(df))

# shift all closing 49 days up
# Create label column by shifting 'Close' up by forecast_out days
df['Price_label'] = df[forecast_col].shift(-forecast_out)
# Display the dataframe with new label column
print(df.head())
print("Count missing values in each column")
print(df.isnull().sum())

# y is called Label
y = df['Price_label']
# x are features
x = df.drop(['Price_label'], axis=1)
print(x)
print(y)

# Print negative forecast_out value
print(-forecast_out)
# Select last forecast_out rows for future prediction
x_lately = x[-forecast_out:]
# Display x_lately
print(x_lately)

# later predictions
# after dropping all null values  ( records)
df.dropna(axis=0,inplace=True)
# Update labels after dropping nulls
y = df['Price_label']
# Update features after dropping nulls
x = df.drop(['Price_label'], axis=1)
# Print label
print("Features")
# Display features
print(x)
# Print label
print("Labels")
# Display labels
print(y)
# Print number of features and labels
print(len(x) , len(y))


# Build / develop a model 
# pickle is to save my model
import pickle    # Import pickle for saving/loading model
from sklearn.model_selection import train_test_split    # Import train_test_split for splitting data

# Split data into train and test sets
X_train , X_test , y_train , y_test = train_test_split(x , y , test_size = 0.2)    
clf = LinearRegression()    # Create LinearRegression model
# feed the data for training 
clf.fit(X_train , y_train) # Training my model     # Train the model

# equation is ready
# Calculate model accuracy on test set
accuracy_in_precicting_the_stock = clf.score(X_test , y_test)
# Print accuracy percentage
print(accuracy_in_precicting_the_stock * 100)
# permanently storing model files ( LR)
with open('linearregression.pickle' , 'wb') as f:    # Open file to save model
    pickle.dump(clf , f)    # Save model to file
pickle_in = open('linearregression.pickle' , 'rb')    # Open file to load model
clf = pickle.load(pickle_in)    # Load model from file
#sample = pd.DataFrame(x_lately)
#len(sample) 
print(clf.intercept_)
print(clf.coef_)

# Create dataframe of coefficients
coeff_df = pd.DataFrame(clf.coef_,x.columns,columns=['Coefficient'])
# Display coefficient dataframe
print(coeff_df)
print(x_lately)
# Predict future stock prices
forecast_set = clf.predict(x_lately)
# Print predicted prices
print("Predicted Stock prices\n\n", forecast_set)
# Print accuracy
print ("\n\nAccuracy :", accuracy_in_precicting_the_stock *100)
# Set column name for predictions
colname =['49thdayprediction']
# Create dataframe for predictions
final_predictions = pd.DataFrame(forecast_set,columns=colname)
# Display predictions
print(final_predictions)
# Print number of predictions
print(len(final_predictions))
print(# Reset index of x_lately
x_lately.reset_index())
print(len(x_lately))
x_lately['49thdayprediction']=forecast_set
print(x_lately)
print(clf.coef_)



new_data =[3.414,-96.12,-96.58,268900140] # one date 
features = np.array(new_data)
print(features)
features.resize(1,4)
Stock_price = clf.predict(features)
print("Predicted Stock price",Stock_price)
# Import pickle for saving/loading model
import pickle
# Open file to save model
with open('Stockprice_prediction.model','wb') as f:
# Save model to file
    pickle.dump(clf,f)
    # Load model from file
Stockprice_regressor =pickle.load(open('Stockprice_prediction.model','rb'))
# Example feature data
data =[3.414,-96.12,-96.58,268900140]
# Convert data to numpy array
features = np.array(data)
# Resize array for prediction
features.resize(1,4)
# Predict price using loaded model
price =Stockprice_regressor.predict(features)
print(price)



# -------------------------------------------------------------
# Simple Steps of Stock Price Regression (for Beginners)
# -------------------------------------------------------------
# 1. Load the stock data from a CSV file using pandas.
# 2. Select and create useful columns (like price change, volume, etc.).
# 3. Prepare the data for prediction: set the target (label) and features.
# 4. Handle missing data by removing rows with null values.
# 5. Split the data into training and testing sets.
# 6. Train a Linear Regression model using the training data.
# 7. Check the model's accuracy using the test data.
# 8. Save the trained model for future use (with pickle).
# 9. Use the model to predict future stock prices.
# 10. Try predicting with new data to see how the model works.
#
# In short: We teach the computer to find patterns in past stock prices, then use those patterns to guess future prices!