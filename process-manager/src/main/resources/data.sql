-- 1. Create Approval Levels (The Chain)
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L1', 'Design Team', 'designer');
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L2', 'Quality Assurance', 'qa_user');
INSERT INTO awlevel (AwLevel, AwlevelDes, UserId) VALUES ('L3', 'Plant Head', 'manager');

-- 2. Create Checklist Questions (The To-Do List)
-- For Designer (Level 1)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Is the logo position correct?', 1);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Are fonts converted to curves?', 1);

-- For QA (Level 2)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Is the barcode scannable?', 2);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Check warning text spelling', 2);
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Verify color pantone codes', 2);

-- For Manager (Level 3)
INSERT INTO awchecklist (Description, awlevelid) VALUES ('Final commercial approval', 3);
