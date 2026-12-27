CREATE DATABASE PharmacyProject;
USE PharmacyProject;

Create table Branch (
    Branch_ID int,
    Branch_Name varchar(32),
    Location varchar(32),
    Primary key (Branch_ID)
);

Create table Employee (
    Employee_ID int,
    Name varchar(32),
    Position varchar(32),
    Salary numeric(10,2),
    Phone varchar(32),
    Branch_ID int not null,
    Primary key (Employee_ID),
    Foreign key (Branch_ID) references Branch(Branch_ID)
);

Create table InsuranceCompany (
    Insurance_ID int,
    Company_Name varchar(32),
    Phone varchar(20),
    Branch_ID int not null,
    Primary key (Insurance_ID),
    Foreign key (Branch_ID) references Branch(Branch_ID)
);

Create table Customer (
    Customer_ID int,
    Name varchar(32),
    Phone varchar(20),
    Insurance_ID int,
    Primary key (Customer_ID)
);

Create table Doctor (
    Doctor_ID int,
    Doctor_Name varchar(32),
    Specialty varchar(32),
    Phone varchar(20),
    Primary key (Doctor_ID)
);

Create table Category (
    Category_ID int,
    Category_Name varchar(32),
    Primary key (Category_ID)
);

Create table Product (
    Product_ID int,
    Product_Name varchar(32),
    Expiry_Date date,
    Price numeric(10,2),
    Category_ID int not null,
    Primary key (Product_ID),
    Foreign key (Category_ID) references Category(Category_ID)
);


Create table Sales (
    Sales_ID int,
    Sale_Date date,
    Total_Amount numeric(10,2),
    Customer_ID int not null,
    Employee_ID int not null,
    Branch_ID int not null,
    Primary key (Sales_ID),
    Foreign key (Customer_ID) references Customer(Customer_ID),
    Foreign key (Employee_ID) references Employee(Employee_ID),
    Foreign key (Branch_ID) references Branch(Branch_ID)
);

Create table Payment (
    Payment_ID int,
    Sale_ID int not null,
    Payment_Date date,
    Amount numeric(10,2),
    Primary key (Payment_ID),
    Foreign key (Sale_ID) references Sales(Sales_ID)
);

Create table Prescription (
    Prescription_ID int,
    Customer_ID int not null,
    Doctor_ID int not null,
    Prescription_Date date,
    Primary key (Prescription_ID),
    Foreign key (Customer_ID) references Customer(Customer_ID),
    Foreign key (Doctor_ID) references Doctor(Doctor_ID)
);

Create table Supplier (
    Supplier_ID int,
    Supplier_Name varchar(32),
    Phone varchar(20),
    Primary key (Supplier_ID)
);

Create table Warehouse (
    Warehouse_ID int,
    Warehouse_Name varchar(32),
    Location varchar(32),
    Primary key (Warehouse_ID)
);

Create table Inventory (
    Inventory_ID int,
    Warehouse_ID int not null,
    Product_ID int not null,
    Quantity int,
    Primary key (Inventory_ID),
    Foreign key (Warehouse_ID) references Warehouse(Warehouse_ID),
    Foreign key (Product_ID) references Product(Product_ID)
);

Create table Distribution (
    Distribution_ID int,
    Branch_ID int not null,
    Warehouse_ID int not null,
    Distribution_Date date,
    Primary key (Distribution_ID),
    Foreign key (Branch_ID) references Branch(Branch_ID),
    Foreign key (Warehouse_ID) references Warehouse(Warehouse_ID)
);

Create table Batch (
    Batch_ID int,
    Product_ID int not null,
    Batch_Number varchar(32),
    Production_Date date,
    Expiry_Date date,
    Quantity int,
    Primary key (Batch_ID),
    Foreign key (Product_ID) references Product(Product_ID)
);


Create table Supply (
    Supplier_ID int,
    Product_ID int,
    Unit_Price double,
    Supply_Date date,
    Primary key (Supplier_ID, Product_ID, Supply_Date),
    Foreign key (Supplier_ID) references Supplier(Supplier_ID),
    Foreign key (Product_ID) references Product(Product_ID)
);

Create table SaleDetails (
    Sale_ID int,
    Product_ID int,
    Quantity int,
    UnitPrice numeric(10,2),
    Primary key (Sale_ID, Product_ID),
    Foreign key (Sale_ID) references Sales(Sales_ID),
    Foreign key (Product_ID) references Product(Product_ID)
);

Create table PrescriptionDetails (
    Prescription_ID int,
    Product_ID int,
    Quantity int,
    Dosage varchar(32),
    Primary key (Prescription_ID, Product_ID),
    Foreign key (Prescription_ID) references Prescription(Prescription_ID),
    Foreign key (Product_ID) references Product(Product_ID)
);

Create table DistributionDetails (
    Distribution_ID int,
    Product_ID int,
    Quantity int,
    Primary key (Distribution_ID, Product_ID),
    Foreign key (Distribution_ID) references Distribution(Distribution_ID),
    Foreign key (Product_ID) references Product(Product_ID)
);



INSERT INTO branch VALUES
(1,'Pharmacy Al-Masyoun','Al-Masyoun'),
(2,'Pharmacy Al-Tireh','Al-Tireh');

INSERT INTO doctor VALUES
(1,'Dr. Mohammad Naser','General Medicine','0599000001'),
(2,'Dr. Rania Khaled','Pediatrics','0599000002'),
(3,'Dr. Ahmad Saleh','Cardiology','0599000003'),
(4,'Dr. Lina Omar','Dermatology','0599000004'),
(5,'Dr. Samer Hasan','Orthopedics','0599000005'),
(6,'Dr. Hala Zaid','Internal Medicine','0599000006');

INSERT INTO category VALUES
(1,'Pain Relief'),
(2,'Antibiotics'),
(3,'Vitamins'),
(4,'Diabetes'),
(5,'Heart Medicines'),
(6,'Allergy'),
(7,'Stomach Care'),
(8,'First Aid'),
(9,'Respiratory'),
(10,'Skin Care'),
(11,'Eye Care'),
(12,'Children Medicines'),
(13,'Women Health'),
(14,'Dental Care'),
(15,'Supplements'),
(16,'Cold and Flu'),
(17,'Blood Pressure'),
(18,'Digestive System'),
(19,'Pain Management'),
(20,'Medical Equipment');

INSERT INTO supplier VALUES
(1,'Jerusalem Medical Supply','022500001'),
(2,'Pal Pharma','022500002'),
(3,'Health Plus','022500003'),
(4,'MedLife Distribution','022500004');

INSERT INTO warehouse VALUES
(1,'Main Warehouse','Ramallah');

INSERT INTO insurancecompany VALUES
(1,'Trust Insurance','022400001',1),
(2,'National Insurance','022400002',2),
(3,'Al-Quds Insurance','022400003',1),
(4,'Arab Care Insurance','022400004',2);

INSERT INTO employee VALUES
(1,'Ahmad Ali','Manager',1800,'0599111111',1),
(2,'Omar Saleh','Pharmacist',1200,'0599222222',1),
(3,'Sara Khaled','Pharmacist',1150,'0599333333',1),
(4,'Mona Ahmad','Cashier',750,'0599444444',1),
(5,'Rami Hasan','Manager',1850,'0599555555',2),
(6,'Lina Naser','Pharmacist',1250,'0599666666',2),
(7,'Yousef Omar','Pharmacist',1100,'0599777777',2),
(8,'Aya Saleh','Cashier',700,'0599888888',2),
(9,'Nour Khaled','Cashier',720,'0599000109',1),
(10,'Kareem Saleh','Pharmacist',1180,'0599000110',1),
(11,'Huda Naser','Assistant',650,'0599000111',2),
(12,'Tariq Ahmad','Cashier',730,'0599000112',2);

INSERT INTO product VALUES
(1,'Panadol','2026-12-31',5.50,1),
(2,'Brufen','2026-10-15',7.00,1),
(3,'Augmentin','2025-09-20',18.00,2),
(4,'Cipro','2025-08-10',15.00,2),
(5,'Vitamin C','2027-01-01',9.00,3),
(6,'Vitamin D','2027-02-01',12.00,3),
(7,'Glucophage','2026-07-01',25.00,4),
(8,'Insulin','2025-12-01',80.00,4),
(9,'Aspirin','2026-05-01',11.00,5),
(10,'Atorvastatin','2026-08-01',45.00,5),
(11,'Cetirizine','2027-03-15',10.00,6),
(12,'Omeprazole','2026-11-20',20.00,7),
(13,'Ventolin','2026-09-10',55.00,9),
(14,'Betadine','2027-04-01',18.00,8),
(15,'Plaster','2028-01-01',8.00,8),
(16,'Gauze','2028-02-01',4.00,8),
(17,'Cough Syrup','2026-12-15',22.00,9),
(18,'Metformin','2026-10-01',18.00,4),
(19,'Bisoprolol','2026-08-20',30.00,5),
(20,'Amlodipine','2026-09-25',28.00,5),
(21,'Nivea Cream','2028-01-01',18.00,10),
(22,'Eye Drops','2027-05-01',14.00,11),
(23,'Children Panadol','2027-08-01',12.00,12),
(24,'Pregnancy Vitamins','2027-09-01',35.00,13),
(25,'Mouth Wash','2028-03-01',20.00,14),
(26,'Omega 3','2027-12-01',30.00,15),
(27,'Coldrex','2027-02-01',16.00,16),
(28,'Concor','2026-11-01',28.00,17),
(29,'Antacid','2027-01-15',10.00,18),
(30,'Voltaren Gel','2027-06-01',22.00,19),
(31,'Digital Thermometer','2030-01-01',45.00,20);

INSERT INTO customer VALUES
(1,'Ali Ahmad','0599111001',1),
(2,'Mona Saleh','0599111002',1),
(3,'Yousef Naser','0599111003',2),
(4,'Rana Khaled','0599111004',2),
(5,'Omar Hasan','0599111005',NULL),
(6,'Aya Ahmad','0599111006',1),
(7,'Lina Saleh','0599111007',NULL),
(8,'Mohammad Omar','0599111008',2),
(9,'Sara Hasan','0599111009',1),
(10,'Ahmad Naser','0599111010',NULL),
(11,'Khaled Rami','0599111011',1),
(12,'Dalia Omar','0599111012',2),
(13,'Hanan Saleh','0599111013',NULL),
(14,'Fadi Naser','0599111014',1),
(15,'Maya Ahmad','0599111015',2),
(16,'Rami Ali','0599111016',NULL),
(17,'Noor Hasan','0599111017',1),
(18,'Tala Khaled','0599111018',2),
(19,'Samer Omar','0599111019',NULL),
(20,'Layan Saleh','0599111020',1);

INSERT INTO inventory VALUES
(1,1,1,150),(2,1,2,120),(3,1,3,40),(4,1,4,35),(5,1,5,80),
(6,1,6,75),(7,1,7,50),(8,1,8,20),(9,1,9,60),(10,1,10,45),
(11,1,11,90),(12,1,12,55),(13,1,13,18),(14,1,14,65),(15,1,15,100),
(16,1,16,140),(17,1,17,30),(18,1,18,45),(19,1,19,25),(20,1,20,38),
(21,1,21,40),(22,1,22,35),(23,1,23,60),(24,1,24,25),(25,1,25,45),
(26,1,26,30),(27,1,27,50),(28,1,28,20),(29,1,29,55),(30,1,30,40),
(31,1,31,15);

INSERT INTO supply VALUES
(1,1,4.00,'2026-01-10'),(1,2,5.00,'2026-01-10'),
(2,3,14.00,'2026-01-12'),(2,4,11.00,'2026-01-12'),
(3,7,20.00,'2026-01-15'),(4,10,35.00,'2026-01-20'),
(1,11,7.00,'2026-02-01'),(2,12,15.00,'2026-02-03'),
(3,13,45.00,'2026-02-05'),(4,14,12.00,'2026-02-07'),
(3,15,5.00,'2026-02-08'),(4,16,2.50,'2026-02-09'),
(1,17,16.00,'2026-02-10'),(2,18,13.00,'2026-02-11'),
(3,19,22.00,'2026-02-12'),(4,20,20.00,'2026-02-13'),
(1,21,12.00,'2026-03-01'),(2,22,9.00,'2026-03-02'),
(3,23,8.00,'2026-03-03'),(4,24,28.00,'2026-03-04'),
(1,25,14.00,'2026-03-05'),(2,26,22.00,'2026-03-06'),
(3,27,11.00,'2026-03-07'),(4,28,20.00,'2026-03-08'),
(1,29,6.00,'2026-03-09'),(2,30,15.00,'2026-03-10'),
(3,31,35.00,'2026-03-11');

INSERT INTO sales VALUES
(1,'2026-06-01',29.00,1,2,1),
(2,'2026-06-02',41.00,2,6,2),
(3,'2026-06-03',15.00,3,2,1),
(4,'2026-06-04',50.00,4,6,2),
(5,'2026-06-05',80.00,5,3,1),
(6,'2026-06-06',90.00,6,7,2),
(7,'2026-06-07',16.50,7,3,1),
(8,'2026-06-08',24.00,8,6,2),
(9,'2026-06-09',44.00,9,2,1),
(10,'2026-06-10',125.00,10,7,2),
(11,'2026-06-11',36.00,11,10,1),
(12,'2026-06-12',48.00,12,6,2),
(13,'2026-06-13',77.00,13,10,1),
(14,'2026-06-14',34.00,14,12,2),
(15,'2026-06-15',116.00,15,3,1),
(16,'2026-06-16',28.00,16,7,2),
(17,'2026-06-17',52.00,17,2,1),
(18,'2026-06-18',84.00,18,6,2),
(19,'2026-06-19',64.00,19,10,1),
(20,'2026-06-20',135.00,20,7,2);

INSERT INTO saledetails VALUES
(1,1,2,5.50),(1,3,1,18.00),
(2,2,2,7.00),(2,5,3,9.00),
(3,4,1,15.00),
(4,7,2,25.00),
(5,8,1,80.00),
(6,10,2,45.00),
(7,1,3,5.50),
(8,6,2,12.00),
(9,9,4,11.00),
(10,8,1,80.00),(10,10,1,45.00),
(11,11,2,10.00),(11,15,2,8.00),
(12,12,2,20.00),(12,16,2,4.00),
(13,13,1,55.00),(13,17,1,22.00),
(14,14,1,18.00),(14,16,4,4.00),
(15,8,1,80.00),(15,18,2,18.00),
(16,20,1,28.00),
(17,19,1,30.00),(17,9,2,11.00),
(18,20,3,28.00),
(19,12,2,20.00),(19,15,3,8.00),
(20,8,1,80.00),(20,13,1,55.00);

INSERT INTO payment VALUES
(1,1,'2026-06-01',29.00),(2,2,'2026-06-02',41.00),
(3,3,'2026-06-03',15.00),(4,4,'2026-06-04',50.00),
(5,5,'2026-06-05',80.00),(6,6,'2026-06-06',90.00),
(7,7,'2026-06-07',16.50),(8,8,'2026-06-08',24.00),
(9,9,'2026-06-09',44.00),(10,10,'2026-06-10',125.00),
(11,11,'2026-06-11',36.00),(12,12,'2026-06-12',48.00),
(13,13,'2026-06-13',77.00),(14,14,'2026-06-14',34.00),
(15,15,'2026-06-15',116.00),(16,16,'2026-06-16',28.00),
(17,17,'2026-06-17',52.00),(18,18,'2026-06-18',84.00),
(19,19,'2026-06-19',64.00),(20,20,'2026-06-20',135.00);

INSERT INTO distribution VALUES
(1,1,1,'2026-05-20'),
(2,2,1,'2026-05-22'),
(3,1,1,'2026-05-25'),
(4,2,1,'2026-05-28'),
(5,1,1,'2026-06-01'),
(6,2,1,'2026-06-03'),
(7,1,1,'2026-06-05'),
(8,2,1,'2026-06-07');

INSERT INTO distributiondetails VALUES
(1,1,50),(1,5,30),
(2,2,40),(2,6,25),
(3,7,20),(3,9,15),
(4,8,10),(4,10,12),
(5,11,25),(5,12,15),
(6,13,10),(6,14,20),
(7,15,40),(7,16,60),
(8,17,18),(8,18,22);

INSERT INTO batch VALUES
(1,1,'B001','2025-01-01','2026-12-31',150),
(2,2,'B002','2025-02-01','2026-10-15',120),
(3,3,'B003','2025-03-01','2025-09-20',40),
(4,4,'B004','2025-04-01','2025-08-10',35),
(5,5,'B005','2025-05-01','2027-01-01',80),
(6,6,'B006','2025-06-01','2027-02-01',75),
(7,7,'B007','2025-07-01','2026-07-01',50),
(8,8,'B008','2025-08-01','2025-12-01',20),
(9,9,'B009','2025-09-01','2026-05-01',60),
(10,10,'B010','2025-10-01','2026-08-01',45),
(11,11,'B011','2025-11-01','2027-03-15',90),
(12,12,'B012','2025-12-01','2026-11-20',55),
(13,13,'B013','2026-01-01','2026-09-10',18),
(14,14,'B014','2026-01-15','2027-04-01',65),
(15,15,'B015','2026-02-01','2028-01-01',100),
(16,16,'B016','2026-02-15','2028-02-01',140),
(17,17,'B017','2026-03-01','2026-12-15',30),
(18,18,'B018','2026-03-15','2026-10-01',45),
(19,19,'B019','2026-04-01','2026-08-20',25),
(20,20,'B020','2026-04-15','2026-09-25',38);

INSERT INTO prescription VALUES
(1,1,1,'2026-06-01'),
(2,2,2,'2026-06-02'),
(3,3,3,'2026-06-05'),
(4,4,1,'2026-06-07'),
(5,5,2,'2026-06-10'),
(6,6,3,'2026-06-12');

INSERT INTO prescriptiondetails VALUES
(1,1,2,'Twice daily'),
(1,3,1,'Once daily'),
(2,5,3,'Once daily'),
(3,7,2,'After meals'),
(4,9,1,'Before sleep'),
(5,11,1,'Once daily'),
(6,18,2,'Twice daily');