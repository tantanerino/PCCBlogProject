-- Declare an in-memory table to hold new users
DECLARE @NewUsers TABLE (
    UserEmail VARCHAR(10),
    UserName VARCHAR(50),
    DOB DATE
)

-- Insert data into the table variable
INSERT INTO @NewUsers (UserEmail, UserName, DOB)
VALUES
('U001', 'Alice Johnson', '1990-05-14'),
('U002', 'Bob Smith', '1985-11-23'),
('U003', 'Charlie Lee', '1992-07-08'),
('U004', 'Diana Patel', '1998-03-30'),
('U005', 'Ethan Brown', '2000-12-17')

-- Insert into the actual [User] table from the variable
INSERT INTO [User] (UserNo, UserName, DOB, CreatedDt)
SELECT UserEmail, UserName, DOB, GETDATE()
FROM @NewUsers
