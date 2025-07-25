DECLARE @UserId INT = 7
DECLARE @PostNo VARCHAR(10) = 'BP001'
DECLARE @PostName VARCHAR(16) = 'My second Post'
DECLARE @PostEntry VARCHAR(MAX) = 'This is the content of my second blog post.'

IF EXISTS (SELECT 1 FROM [User] WHERE UserId = @UserId)
BEGIN
	INSERT INTO BlogPost (UserId, PostNo, PostName, PostEntry)
	VALUES (@UserId, @PostNo, @PostName, @PostEntry)
	PRINT 'Blog post inserted successfully.'
END
ELSE
BEGIN
	PRINT 'User Id does not exist'
END