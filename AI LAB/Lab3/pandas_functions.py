import pandas as pd
import numpy as np

data = {
    'Name': ['Amit', 'Swayam', 'Ishant', 'Rishul', 'Deepak'],
    'Age': [25, 19, 22, 21, 20],
    'Salary': [50000, 60000, 70000, 80000, 90000],
    'Department': ['HR', 'IT', 'Finance', 'IT', 'IT']
}

df = pd.DataFrame(data)
print("1. DataFrame:\n", df)

print("\n2. Head:\n", df.head(3))
print("\n3. Tail:\n", df.tail(2))
print("\n4. Columns:", df.columns)
print("\n5. Data types:\n", df.dtypes)
print("\n6. Shape:", df.shape)
print("\n7. Info:")
df.info()

print("\n8. Describe:\n", df.describe())
print("\n9. Unique Departments:", df['Department'].unique())
print("\n10. Value counts:\n", df['Department'].value_counts())

print("\n11. Filter Age > 19:\n", df[df['Age'] > 19])
print("\n12. Group by Department:\n", df.groupby('Department')['Salary'].mean())

df['Bonus'] = df['Salary'] * 0.10
print("\n13. Add column:\n", df)

df_sorted = df.sort_values(by='Age', ascending=False)
print("\n14. Sorted by Age desc:\n", df_sorted)

df_dropped = df.drop('Bonus', axis=1)
print("\n15. Drop column:\n", df_dropped)

print("\n16. Null check:\n", df.isnull())
print("\n17. Fill NA:\n", df.fillna(0))

df2 = df.copy()
df2.loc[1, 'Salary'] = np.nan
print("\n18. With NaN:\n", df2)
print("\n19. Drop NA:\n", df2.dropna())

print("\n20. Rename column:\n", df.rename(columns={'Salary': 'AnnualSalary'}))
