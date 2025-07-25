CREATE TABLE [User] (
    UserId INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    UserEmail VARCHAR(10),
    UserName VARCHAR(16),
    DOB DATE,
    CreatedDt DATETIME
)

