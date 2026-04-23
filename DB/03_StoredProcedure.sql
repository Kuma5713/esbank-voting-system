CREATE PROCEDURE sp_GetVoteItemsWithCount
AS
BEGIN
    
    SET NOCOUNT ON
    
    SELECT 
        v.ItemNo, 
        v.ItemName, 
        COUNT(r.RecordNo) AS VoteCount
    FROM 
        VoteItem v
    LEFT JOIN 
        VoteRecord r ON v.ItemNo = r.ItemNo
    GROUP BY 
        v.ItemNo, 
        v.ItemName
END
GO

CREATE PROCEDURE sp_AddVoteRecord
    @ItemNo INT,
    @VoterName NVARCHAR(50)
AS
BEGIN
    SET NOCOUNT ON;
    INSERT INTO VoteRecord (ItemNo, VoterName)
    VALUES (@ItemNo, @VoterName);
END
GO

CREATE PROCEDURE sp_AddVoteItem
    @ItemName NVARCHAR(50)
AS

BEGIN
    SET NOCOUNT ON;
    INSERT INTO VoteItem (ItemName) VALUES (@ItemName);
END
GO

CREATE PROCEDURE sp_DeleteVoteItem
    @ItemNo INT
AS
BEGIN
    SET NOCOUNT ON;
    DELETE FROM VoteItem WHERE ItemNo = @ItemNo;
END
GO