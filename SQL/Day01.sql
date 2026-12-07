-- Database Created
create database Practice;
use Practice;

-- Table Created
create table Student(RollNo int, Name varchar(50), Age int, City varchar(50), Course varchar(50));

-- Alter Table
Alter table Student add MobileNo varchar(15);

-- Insert Table
Insert into Student values(101, "Anisha", 21, "Pune", "MCA", 8767342089),
						  (102, "Tanisha", 19, "Mumbai", "BSC", 9078563487),
                          (103, "Disha", 22, "Dhile", "MSC" , 8956342109);
                          
-- Describe Table
desc Student;

-- Show Table
select * from Student;

-- Update Record
update Student set Age=20 where RollNo=102;

-- Delete Record or Table
delete from Student where RollNo=102;
delete from Student;
