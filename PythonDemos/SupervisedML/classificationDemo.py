import pandas as pd  # Import pandas for data manipulation and analysis
import numpy as np  # Import numpy for numerical operations
import matplotlib.pyplot as plt  # Import matplotlib for plotting
#%matplotlib inline  # Jupyter magic to display plots inline
import seaborn as sns  # Import seaborn for statistical data visualization
import warnings  # Import warnings module to handle warning messages
warnings.filterwarnings('ignore')  # Suppress warning messages for cleaner output
from sklearn.preprocessing import OneHotEncoder  # Import OneHotEncoder for one-hot encoding
from sklearn.preprocessing import OrdinalEncoder  # Import OrdinalEncoder for ordinal encoding
import category_encoders as ce  # Import category_encoders for frequency encoding

# modeling
from sklearn.naive_bayes import GaussianNB  # Import Gaussian Naive Bayes classifier
from sklearn.tree import DecisionTreeClassifier  # Import Decision Tree classifier

# splitting data and model evaluation
from sklearn.metrics import recall_score, f1_score, roc_auc_score, make_scorer, classification_report, confusion_matrix  # Import metrics for model evaluation
from sklearn.model_selection import train_test_split  # Import function to split data into train and test sets

# read data
df = pd.read_csv('./SupervisedML/Customer-Churn-Records.csv', encoding='utf-8')  # Load the CSV data into a pandas DataFrame

# print shape of data
print('Number of instances : ', df.shape[0])  # Print number of rows (instances)
print('Number of features : ', df.shape[1])  # Print number of columns (features)

print(df.head(5))  # Display the first 5 rows of the DataFrame

print(df.info())  # Print summary information about the DataFrame

print(df.shape)  # Show (rows, columns) tuple of the DataFrame

# initialize category and numeric data
category = [i for i in df.columns if df[i].dtype == 'object']  # List of categorical columns
numerical = [i for i in df.columns if df[i].dtype != 'object']  # List of numerical columns

# show statistical summary of numeric data
print(df[numerical].describe().T)  # Show summary statistics for numerical columns

# show statistical summary of category data
print(df[category].describe().T)  # Show summary statistics for categorical columns

print(df.isnull().sum())  # Check for missing values in each column

# create a new column 'Age Group' based on the 'Age' column
df['Age Group'] = pd.cut(df['Age'], bins=[0, 30, 40, 50, 60, np.inf], labels=['<30', '30-40', '40-50', '50-60', '60+'])  # Bin ages into groups

print(df.head())  # Show first few rows including new 'Age Group' column

print(df.drop(['RowNumber', 'Surname','CustomerId'], axis=1, inplace=True))  # Remove unnecessary columns from DataFrame
print(df.columns)  # Display remaining column names

# identify categorical columns in the DataFrame
category = [i for i in df.columns if df[i].dtype == 'object']  # List all categorical columns

# iterate over each categorical column
for col in category:
    # print the value counts for the current column
    print(df[col].value_counts())  # Show frequency of each category in the column
    print()  # Print a blank line for readability


print(df[category].columns)  # Display names of categorical columns

# define a function to encode category data into numeric
def encode_data(data, columns, method):
    # one-hot encoding
    if method == 'ohe':
        encoded_columns = pd.get_dummies(data[columns], prefix=columns)  # Create one-hot encoded columns
        data = pd.concat([data, encoded_columns], axis=1)  # Concatenate encoded columns to DataFrame
        data.drop(columns, axis=1, inplace=True)   # Drop original categorical columns
    # ordinal encoding
    elif method == 'ordinal':
        ordinal_enc = OrdinalEncoder()  # Create ordinal encoder
        encoded_columns = ordinal_enc.fit_transform(data[columns])  # Transform columns to ordinal values
        data[columns] = encoded_columns  # Replace original columns with encoded values
        data[columns] = encoded_columns.astype(int)  # Ensure encoded values are integers
    # frequency encoding
    elif method == 'frequency':
        encoder = ce.CountEncoder(cols=columns)  # Create frequency encoder
        data = encoder.fit_transform(data)  # Transform columns to frequency counts
        # for column in columns:
        #     frequency_encoding = data[column].value_counts(normalize=True).to_dict()
        #     data[column] = data[column].replace(frequency_encoding)
    return data  # Return the encoded DataFrame

ordinal_columns = ['Geography', 'Gender', 'Card Type', 'Age Group']  # Columns to encode with ordinal encoding

train = df.copy()  # Create a copy of the DataFrame for training

# apply the 'encode_data' function to 'ordinal_columns'
train = encode_data(train, ordinal_columns, method='ordinal')  # Encode specified columns using ordinal encoding

print(train)  # Display the encoded training DataFrame
print(df.shape)  # Show shape of the original DataFrame
print(train.shape)  # Show shape of the encoded training DataFrame

sns.set_theme(style="whitegrid")  # Set seaborn theme for plots

chart = 'Number of Bank Customer By Target'  # Chart title

plt.figure(figsize=(4, 4))  # Set figure size
plt.suptitle(f'{chart}', y=1)  # Set chart title position

# plotting countplot based on the target variable
g = sns.countplot(x='Exited', data=df, palette='muted')  # Plot count of target variable
g.set(ylabel='Number', xlabel='Target')  # Set axis labels

# customize xticks
plt.xticks([0, 1], ['Retain', 'Churn'], fontsize=11)  # Set tick labels for target classes

# annotate the percentage on the chart
total = len(df['Exited'])  # Total number of samples
for p in g.patches:
    height = p.get_height()  # Get bar height
    percentage = (height / total) * 100  # Calculate percentage
    g.annotate(f'{percentage:.1f}%', (p.get_x() + p.get_width() / 2, height + 200), \
                ha='center', va='bottom', fontsize=12)  # Annotate percentage above bar

plt.show()  # Display the plot

# parameter description
"""
Parameters:
    data (DataFrame): The input data.
    column (str): The variable to be plotted on the x-axis (or y-axis, based on the `orient` parameter).
    hue (str): The third variable to differentiate categories (optional).
    label (str): The label for the variable on the x-axis (or y-axis).
    max_sample (int): The maximum number of categories to be shown on the plot.
    num_x_ticks (int): The number of x-axis ticks to be customized.
    x_ticks (list): The list of x-axis tick labels to be customized.
    width (float): The width of the plot.
    height (float): The height of the plot.
    y_title (float): The distance between the title and the plot.
    orient (str): The orientation of the plot ('vertical' or 'horizontal').
    title (str): The title of the plot.
"""

# define a procedure to plot countplot for univariate analysis
def countplot_univariate(data, column, hue, label, max_sample, num_x_ticks, x_ticks, width, height, y_title, orient, title):
    # create a new figure with the specified width, height and title
    plt.figure(figsize=(width, height))  # Set figure size
    plt.suptitle(f'{title}', y=y_title)  # Set chart title position

    # determine the order of the categories based on the maximum sample size
    order = data[column].value_counts().nlargest(max_sample).index if max_sample > 0 else data[column].value_counts().index  # Get category order

    # create a countplot based on the specified orientation
    if orient == 'vertical':
        g = sns.countplot(x=column, hue=hue, order=order, data=data, palette='muted')  # Vertical countplot
        g.set(xlabel=label, ylabel='Number')  # Set axis labels
    elif orient == 'horizontal':
        g = sns.countplot(y=column, hue=hue, order=order, data=data, palette='muted')  # Horizontal countplot
        g.set(xlabel='Number', ylabel=label)  # Set axis labels

    plt.legend(title='Exited', labels=['Retain', 'Churn'], fontsize=11)  # Set legend

    # customize the x-axis ticks if the number of ticks is specified
    if num_x_ticks > 0:
        x_ticks_list = list(range(num_x_ticks))  # Create tick positions
        plt.xticks(x_ticks_list, x_ticks, fontsize=11)  # Set custom tick labels

    # calculate the total number of observations
    total = len(data[column])  # Total samples

    # add percentage annotations to the bars
    for p in g.patches:
        if orient == 'vertical':
            height = p.get_height()  # Bar height
            percentage = (height / total) * 100  # Percentage
            g.annotate(f'{percentage:.1f}%', (p.get_x() + (p.get_width() + 0.05) / 2, height + 50), \
                        ha='center', va='bottom', fontsize=12)  # Annotate percentage
        elif orient == 'horizontal':
            width = p.get_width()  # Bar width
            percentage = (width / total) * 100  # Percentage
            g.annotate(f'{percentage:.1f}%', (width + 25, p.get_y() + p.get_height() / 2), \
                       ha='left', va='center', fontsize=11)  # Annotate percentage
    plt.show()  # Display the plot

    # initialize chart title
chart = 'Number of Bank Customer by Age Group'  # Chart title

# apply the procedure to plot the chart
countplot_univariate(df, 'Age Group', 'Exited', 'Age Group', 0, 0, None, 6, 5, 1, \
                     'vertical', chart)  # Plot countplot for Age Group vs Exited

# initialize chart title
chart = 'Number of Bank Customer by Geography'  # Chart title

# apply the procedure to plot the chart
countplot_univariate(df, 'Geography', 'Exited', 'Geography', 0, 0, None, 5, 5, 1, \
                     'vertical', chart)  # Plot countplot for Geography vs Exited

# initialize chart title
chart = 'Number of Bank Customer by Member Activity Status'  # Chart title

# apply the procedure to plot the chart
countplot_univariate(df, 'IsActiveMember', 'Exited', 'Active Member', 0, 2, ['Yes', 'No'], 5, 5, 1, \
                     'vertical', chart)  # Plot countplot for IsActiveMember vs Exited

# initialize chart title
chart = 'Number of Bank Customer by Credit Card Ownership Status'  # Chart title

# apply the procedure to plot the chart
countplot_univariate(df, 'HasCrCard', 'Exited', 'Has Credit Card', 0, 2, ['Yes', 'No'], 5, 5, 1, \
                     'vertical', chart)  # Plot countplot for HasCrCard vs Exited

# initialize chart title
chart = 'Number of Bank Customer by Card Type'  # Chart title

# apply the procedure to plot the chart
countplot_univariate(df, 'Card Type', 'Exited', 'Card Type', 0, 0, None, 5, 5, 1, \
                     'vertical', chart)  # Plot countplot for Card Type vs Exited

# initialize chart title
chart = 'Number of Bank Customer by Number of Products'  # Chart title

# apply the procedure to plot the chart
countplot_univariate(df, 'NumOfProducts', 'Exited', 'Number of Products', 0, 0, None, 5, 5, 1, \
                     'vertical', chart)  # Plot countplot for NumOfProducts vs Exited

chart = 'Number of Bank Customer By Satisfaction Score'  # Chart title

g = sns.catplot(x='Satisfaction Score', data=df, kind='count', height=5, palette='RdBu')  # Plot count of Satisfaction Score
g.set(ylabel='Number', xlabel='Satisfaction Score')  # Set axis labels
g.fig.suptitle(f'{chart}', y=1.05)  # Set chart title position
            
total = len(df)  # Total number of samples
for p in g.ax.patches:
    height = p.get_height()  # Get bar height
    percentage = (height / total) * 100  # Calculate percentage
    g.ax.annotate(f'{percentage:.1f}%', (p.get_x() + p.get_width() / 2., height + 25),
                  ha='center', va='bottom', fontsize=12)  # Annotate percentage above bar
            
plt.show()  # Display the plot

# initialize chart title
chart = 'Number of Bank Customer by Complain Status'  # Chart title

# apply the procedure to plot the chart
countplot_univariate(df, 'Complain', 'Exited', 'Complain', 0, 2, ['No', 'Yes'], 5, 5, 1, \
                     'vertical', chart)  # Plot countplot for Complain vs Exited

chart = 'Heatmap of Feature Correlation'  # Chart title

plt.figure(figsize=(10, 10))  # Set figure size
plt.suptitle(f'{chart}', y=0.94)  # Set chart title position

# plot a heatmap of feature correlation
sns.heatmap(train.corr(), annot=True, fmt='.1f')  # Plot heatmap of feature correlations
plt.show()  # Display the plot

def plot_cm(cm, chart):
    # set figure size and title
    plt.figure(figsize=(6, 5))  # Set figure size
    plt.suptitle(f'Confusion Matrix of {chart}', y=1)  # Set chart title position

    # initialize TP, TN, FN, and FP counts
    group_names = ['True Negative', 'False Negative', 'False Positive', 'True Positive']  # Confusion matrix group names
    group_initial = ['(TN)','(FN)','(FP)','(TP)']  # Initials for groups
    group_percentages = ["{0:.2%}".format(value) for value in cm.flatten()/np.sum(cm)]  # Calculate percentages

    # create label strings with counts and percentages
    labels = [f"{v1}\n{v2}\n\n{v3}" for v1, v2, v3 in zip(group_names, group_initial, group_percentages)]  # Create labels
    labels = np.asarray(labels).reshape(2,2)  # Reshape labels for heatmap

    # plot heatmap of the confusion matrix
    g = sns.heatmap(cm, annot=labels, fmt='', cmap='Blues')  # Plot confusion matrix heatmap
    g.set_xlabel('Actual')  # Set x-axis label
    g.set_ylabel('Predicted')  # Set y-axis label
    plt.show()  # Display the plot

    print(train.head())  # Display first few rows of the training DataFrame

    sns.set_theme(style="white")  # Set seaborn theme for plots

# initialize X as features and y as target
X = train.drop(['Exited'], axis=1).values  # Features for model training
y = train['Exited'].values  # Target variable

# split the data into train and test sets with a test size of 10%
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.1, stratify=y, random_state=21)  # Split data into train/test sets

print(X)
print(y)

print(train['Exited'].value_counts())  # Count number of retained and churned customers

# initialize the Naive Bayes classifier and fit it to the resampled training data
NB_classifier = GaussianNB()  # Create Gaussian Naive Bayes classifier
NB_classifier.fit(X_train, y_train)  # Train classifier on training data

# make predictions on the test data
y_pred = NB_classifier.predict(X_test)  # Predict target values for test data

# calculate metric evaluation and confusion matrix
recall = recall_score(y_test, y_pred)  # Calculate recall score
cm = confusion_matrix(y_test, y_pred)  # Compute confusion matrix

# print the result
print("="*55)  # Print separator
print("Recall       :", recall)  # Print recall score
print("ROC-AUC Score:", roc_auc_score(y_test, y_pred))  # Print ROC-AUC score

print("="*55)  # Print separator
print("Classification Report:\n\n", classification_report(y_test, y_pred))  # Print classification report
print("="*55)  # Print separator

print("Confusion Matrix:\n\n", cm)  # Print confusion matrix
print("="*55)  # Print separator
print("Recall       :", recall)  # Print recall score
print("ROC-AUC Score:", roc_auc_score(y_test, y_pred))  # Print ROC-AUC score

print("="*55)  # Print separator
print("Classification Report:\n\n", classification_report(y_test, y_pred))  # Print classification report
print("="*55)  # Print separator

print("Confusion Matrix:\n\n", cm)  # Print confusion matrix
print("="*55)  # Print separator

chart = 'Naive Bayes'  # Chart title

# plot the confusion matrix
plot_cm(cm, chart)  # Plot confusion matrix for Naive Bayes results

# initialize the Logistic Regression classifier and fit it to the resampled training data
DT_classifier = DecisionTreeClassifier()  # Create Decision Tree classifier
DT_classifier.fit(X_train, y_train)  # Train classifier on training data

# make predictions on the test data
y_pred = DT_classifier.predict(X_test)  # Predict target values for test data

# calculate metric evaluation and confusion matrix
recall = recall_score(y_test, y_pred)  # Calculate recall score
cm = confusion_matrix(y_test, y_pred)  # Compute confusion matrix

# print the result
print("="*55)  # Print separator
print("Recall       :", recall)  # Print recall score
print("ROC-AUC Score:", roc_auc_score(y_test, y_pred))  # Print ROC-AUC score

print("="*55)  # Print separator
print("Classification Report:\n\n", classification_report(y_test, y_pred))  # Print classification report
print("="*55)  # Print separator

print("Confusion Matrix:\n\n", cm)  # Print confusion matrix
print("="*55)  # Print separator

chart = 'Decision Tree'  # Chart title

# plot the confusion matrix
plot_cm(cm, chart)  # Plot confusion matrix for Decision Tree results

# create a dataframe to store the predictions and concatenate the predictions with the original train dataframe
predictions = pd.DataFrame({'Prediction': DT_classifier.predict(train.drop('Exited', axis=1))})  # Predict on all training data
result = pd.concat([predictions, train], axis=1).rename(columns={'Exited': 'Actual', 'Prediction': 'Predicted'})  # Combine predictions and actuals

# select the desired columns for the result DataFrame
columns = ['Actual', 'Predicted', 'Gender', 'Age', 'Geography', 'Tenure', 'CreditScore', 'Balance', 'NumOfProducts',
           'HasCrCard', 'Card Type', 'IsActiveMember', 'EstimatedSalary', 'Complain', 'Satisfaction Score', 'Point Earned']  # Columns to keep
result = result[columns]  # Filter columns

# map the numerical labels to their corresponding Churn status
result['Exited (Actual)'] = result['Actual'].map({1: 'Churn', 0: 'Retain'})  # Map actual values to labels
result['Exited (Predicted)'] = result['Predicted'].map({1: 'Churn', 0: 'Retain'})  # Map predicted values to labels

result.head()  # Display first few rows of the result DataFrame

# export data to csv file
result.to_csv('result.csv', index=False)  # Save result DataFrame to CSV file