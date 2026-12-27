#1. Retrieve details of all branches located in a specific city
SELECT *
FROM Branch
WHERE Location = ?;

#2. Retrieve the names of all branches sorted alphabetically
SELECT Branch_Name
FROM Branch
ORDER BY Branch_Name;

#3. Retrieve the names and locations of all branches
SELECT Branch_Name, Location
FROM Branch;

#4. Retrieve staff members at a specific branch, sorted by staff name
SELECT Name, Position, Salary
FROM Employee
WHERE Branch_ID = ?
ORDER BY Name;

#5. Retrieve the names of all managers at each branch, sorted by branch number
SELECT Branch_ID, Name
FROM Employee
WHERE Position = 'Manager'
ORDER BY Branch_ID;

#6. Retrieve the total number of employees in each branch
SELECT Branch_ID, COUNT(*) AS Total_Employees
FROM Employee
GROUP BY Branch_ID;

#7. Retrieve employees whose salary is greater than a specific amount
SELECT *
FROM Employee
WHERE Salary > ?;

# 8. Retrieve employees working in a specific position
SELECT *
FROM Employee
WHERE Position = ?;
 
#9. Retrieve medicine name, category, price, and expiry date
SELECT p.Product_Name, c.Category_Name, p.Price, p.Expiry_Date
FROM Product p
JOIN Category c ON p.Category_ID = c.Category_ID
ORDER BY c.Category_Name;

#10. Retrieve all medicines that expire before a specific date
SELECT p.Product_Name, b.Expiry_Date
FROM Product p
JOIN Batch b ON p.Product_ID = b.Product_ID
WHERE b.Expiry_Date < ?;

#11. Retrieve medicines sorted by price
SELECT *
FROM Product
ORDER BY Price;

#12. Retrieve the total number of medicines in each category
SELECT c.Category_Name, COUNT(p.Product_ID) AS Total_Medicines
FROM Category c
JOIN Product p ON c.Category_ID = p.Category_ID
GROUP BY c.Category_Name;

#13. Retrieve medicines belonging to a specific category
SELECT p.Product_Name, p.Price
FROM Product p
JOIN Category c ON p.Category_ID = c.Category_ID
WHERE c.Category_Name = ?;

#14. Retrieve names and quantities of all medicines available in warehouse
SELECT p.Product_Name, SUM(i.Quantity) AS Total_Quantity
FROM Product p
JOIN Inventory i ON p.Product_ID = i.Product_ID
GROUP BY p.Product_ID, p.Product_Name;

#15. Retrieve medicines in warehouse with quantities greater than value
SELECT p.Product_Name, i.Quantity
FROM Product p
JOIN Inventory i ON p.Product_ID = i.Product_ID
WHERE i.Quantity > ?;

#16. Retrieve total quantity of all medicines in warehouse
SELECT SUM(Quantity) AS Total_Quantity
FROM Inventory;

#17. Retrieve medicines with low stock
SELECT p.Product_Name, i.Quantity
FROM Product p
JOIN Inventory i ON p.Product_ID = i.Product_ID
WHERE i.Quantity < ?;

#18. Retrieve names and categories of medicines supplied by specific supplier
SELECT p.Product_Name,
       c.Category_Name
FROM Supplier s
JOIN Supply sp
     ON s.Supplier_ID = sp.Supplier_ID
JOIN Product p
     ON sp.Product_ID = p.Product_ID
JOIN Category c
     ON p.Category_ID = c.Category_ID
WHERE s.Supplier_ID = ?;

#19.Retrieve names of suppliers who supply a specific medicine
SELECT DISTINCT s.Supplier_Name
FROM Supplier s
JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
JOIN Product p ON sp.Product_ID = p.Product_ID
WHERE p.Product_Name = ?;

#20.Retrieve total number of medicines supplied by each supplier
SELECT s.Supplier_Name,COUNT(DISTINCT sp.Product_ID) AS Total_Medicines
FROM Supplier s
JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
GROUP BY s.Supplier_Name;

#21. Retrieve suppliers who supply more than a specific number of medicines
SELECT s.Supplier_Name,COUNT(DISTINCT sp.Product_ID) AS Total_Medicines
FROM Supplier s
JOIN Supply sp
     ON s.Supplier_ID = sp.Supplier_ID
GROUP BY s.Supplier_Name
HAVING COUNT(sp.Product_ID) > ?;

#22. Retrieve all distribution records sent to a specific branch, sorted by date
SELECT *
FROM Distribution
WHERE Branch_ID = ?
ORDER BY Distribution_Date;

#23. Retrieve total quantity of medicines distributed to each branch
SELECT d.Branch_ID, SUM(dd.Quantity) AS Total_Quantity
FROM Distribution d
JOIN DistributionDetails dd ON d.Distribution_ID = dd.Distribution_ID
GROUP BY d.Branch_ID;

#24. Retrieve branch names, medicines, quantities, and distribution dates
SELECT b.Branch_Name,
       p.Product_Name,
       dd.Quantity,
       d.Distribution_Date
FROM Branch b
JOIN Distribution d ON b.Branch_ID = d.Branch_ID
JOIN DistributionDetails dd ON d.Distribution_ID = dd.Distribution_ID
JOIN Product p ON dd.Product_ID = p.Product_ID;

#25. Retrieve all distributions made on a specific date
SELECT *
FROM Distribution
WHERE Distribution_Date = ?;

#26. List all customers who bought a certain product from a specific branch
SELECT DISTINCT Customer.Name
FROM Customer
JOIN Sales ON Customer.Customer_ID = Sales.Customer_ID
JOIN SaleDetails ON Sales.Sales_ID = SaleDetails.Sale_ID
JOIN Product ON SaleDetails.Product_ID = Product.Product_ID
WHERE Product.Product_Name = ?
AND Sales.Branch_ID = ?;


#27. Retrieve the most selling category across all branches within a period
SELECT c.Category_Name,
       SUM(sd.Quantity) AS Total_Sold
FROM Category c
JOIN Product p ON c.Category_ID = p.Category_ID
JOIN SaleDetails sd ON p.Product_ID = sd.Product_ID
JOIN Sales s ON sd.Sale_ID = s.Sales_ID
WHERE s.Sale_Date BETWEEN ? AND ?
GROUP BY c.Category_Name
ORDER BY Total_Sold DESC;

#28. Retrieve the branch with the highest total sales amount in a specific month
SELECT b.Branch_Name,SUM(s.Total_Amount) AS Total_Sales
FROM Branch b
JOIN Sales s ON b.Branch_ID = s.Branch_ID
WHERE MONTH(s.Sale_Date) = ?
GROUP BY b.Branch_Name
ORDER BY Total_Sales DESC;

#29. List all sale details of a specific customer and employees responsible
SELECT c.Name AS Customer_Name,
       e.Name AS Employee_Name,
       s.Sales_ID,
       s.Sale_Date,
       p.Product_Name,
       sd.Quantity,
       sd.UnitPrice
FROM Customer c
JOIN Sales s ON c.Customer_ID = s.Customer_ID
JOIN Employee e ON s.Employee_ID = e.Employee_ID
JOIN SaleDetails sd ON s.Sales_ID = sd.Sale_ID
JOIN Product p ON sd.Product_ID = p.Product_ID
WHERE c.Customer_ID = ?;

#30. List all suppliers who supply a specific product to a specific branch only
SELECT DISTINCT s.Supplier_Name
FROM Supplier s
JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
JOIN Product p ON sp.Product_ID = p.Product_ID
JOIN DistributionDetails dd ON p.Product_ID = dd.Product_ID
JOIN Distribution d ON dd.Distribution_ID = d.Distribution_ID
WHERE p.Product_Name = ? AND d.Branch_ID = ?;


#31. Retrieve the average salary of employees in each branch
SELECT e.Branch_ID, AVG(e.Salary) AS Average_Salary
FROM Employee e
GROUP BY e.Branch_ID;

#32. Retrieve medicines with prices between a specific range
SELECT *
FROM Product
WHERE Price BETWEEN ? AND ?;

#33. Retrieve suppliers who supply medicines to specific branches
SELECT DISTINCT s.Supplier_Name, d.Branch_ID
FROM Supplier s
JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
JOIN Product p ON sp.Product_ID = p.Product_ID
JOIN DistributionDetails dd ON p.Product_ID = dd.Product_ID
JOIN Distribution d ON dd.Distribution_ID = d.Distribution_ID
WHERE d.Branch_ID = ?;

#34. Retrieve products with prices above the average product price
SELECT Product_Name, Price
FROM Product
WHERE Price >
(
	SELECT AVG(Price)
	FROM Product
);

#35. Retrieve products that have never been sold
SELECT p.Product_ID,
       p.Product_Name
FROM Product p
WHERE NOT EXISTS
(
    SELECT sd.Sale_ID
    FROM SaleDetails sd
    WHERE sd.Product_ID = p.Product_ID
);