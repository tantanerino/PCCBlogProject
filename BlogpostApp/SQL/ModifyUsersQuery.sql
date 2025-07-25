DECLARE @PostId INT = 1
DECLARE @NewPostName VARCHAR(16) = 'Updated Title'
DECLARE @NewPostEntry VARCHAR(MAX) = NULL

UPDATE BlogPost
SET 
    PostName = CASE 
        WHEN @NewPostName IS NOT NULL THEN @NewPostName 
        ELSE PostName 
    END,
    PostEntry = CASE 
        WHEN @NewPostEntry IS NOT NULL THEN @NewPostEntry 
        ELSE PostEntry 
    END
WHERE PostId = @PostId
