-- 投票項目
CREATE TABLE VoteItem (
    ItemNo INT IDENTITY(1,1) PRIMARY KEY,
    ItemName NVARCHAR(50) NOT NULL
);

-- 投票紀錄
CREATE TABLE VoteRecord (
    RecordNo INT IDENTITY(1,1) PRIMARY KEY, 
    VoterName NVARCHAR(50) NOT NULL,        
    ItemNo INT NOT NULL,                    
    VoteTime DATETIME DEFAULT GETDATE(),    
    FOREIGN KEY (ItemNo) REFERENCES VoteItem(ItemNo) ON DELETE CASCADE
);