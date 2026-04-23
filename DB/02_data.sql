-- 清資料
DELETE FROM VoteRecord;
DELETE FROM VoteItem;
DBCC CHECKIDENT ('VoteItem', RESEED, 0);

-- 新增投票項目
INSERT INTO VoteItem (ItemName) VALUES 
('電腦'),
('滑鼠');

-- 新增投票紀錄
INSERT INTO VoteRecord (VoterName, ItemNo) VALUES 
('Leo', 1),
('Sandy', 1),
('Sandy', 2),
('Randy', 2),
('RSY', 2);