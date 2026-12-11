USE fightclub_tp;

INSERT INTO membre (id, nom, prenom, telephone, email, date_inscription, actif) VALUES
(1,'Amrani','Sara','0612345678','sara@example.com',CURRENT_DATE,1),
(2,'Bennani','Youssef','0623456789','youssef@example.com',CURRENT_DATE,1),
(3,'Alaoui','Salma','0634567890','salma@example.com',CURRENT_DATE,1),
(4,'Idrissi','Omar','0645678901','omar@example.com',CURRENT_DATE,1),
(5,'Tazi','Meryem','0656789012','meryem@example.com',CURRENT_DATE,1),
(6,'Fassi','Anas','0667890123','anas@example.com',CURRENT_DATE,1),
(7,'Berrada','Nour','0678901234','nour@example.com',CURRENT_DATE,1),
(8,'Lahlou','Adam','0689012345','adam@example.com',CURRENT_DATE,1),
(9,'Mansouri','Lina','0690123456','lina@example.com',CURRENT_DATE,1),
(10,'Khalfi','Rayan','0601234567','rayan@example.com',CURRENT_DATE,1)
ON DUPLICATE KEY UPDATE email = VALUES(email);

INSERT INTO abonnement (id, membre_id, type, date_debut, date_fin, prix) VALUES
(1,1,'Mensuel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 30 DAY),180.00),
(2,2,'Trimestriel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 90 DAY),450.00),
(3,3,'Annuel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 365 DAY),1500.00),
(4,4,'Mensuel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 30 DAY),180.00),
(5,5,'Trimestriel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 90 DAY),450.00),
(6,6,'Annuel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 365 DAY),1500.00),
(7,7,'Mensuel',DATE_SUB(CURRENT_DATE,INTERVAL 60 DAY),DATE_SUB(CURRENT_DATE,INTERVAL 30 DAY),180.00),
(8,8,'Trimestriel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 90 DAY),450.00),
(9,9,'Annuel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 365 DAY),1500.00),
(10,10,'Mensuel',CURRENT_DATE,DATE_ADD(CURRENT_DATE,INTERVAL 30 DAY),180.00)
ON DUPLICATE KEY UPDATE id = VALUES(id);

INSERT INTO seance (id, titre, coach, date_heure, capacite) VALUES
(1,'Boxe débutant','Karim',DATE_ADD(NOW(),INTERVAL 1 DAY),12),
(2,'Fitness général','Nadia',DATE_ADD(NOW(),INTERVAL 2 DAY),15),
(3,'Cardio','Karim',DATE_ADD(NOW(),INTERVAL 3 DAY),12),
(4,'Renforcement','Yassine',DATE_ADD(NOW(),INTERVAL 4 DAY),10),
(5,'Boxe intermédiaire','Nadia',DATE_ADD(NOW(),INTERVAL 5 DAY),12),
(6,'Circuit training','Yassine',DATE_ADD(NOW(),INTERVAL 6 DAY),14),
(7,'Mobilité','Karim',DATE_ADD(NOW(),INTERVAL 7 DAY),10),
(8,'Fitness général','Nadia',DATE_ADD(NOW(),INTERVAL 8 DAY),15),
(9,'Cardio','Yassine',DATE_ADD(NOW(),INTERVAL 9 DAY),12),
(10,'Renforcement','Karim',DATE_ADD(NOW(),INTERVAL 10 DAY),10)
ON DUPLICATE KEY UPDATE id = VALUES(id);

INSERT INTO reservation (membre_id, seance_id) VALUES
(1,1),(2,2),(3,3),(4,4),(5,5),(6,6),(8,7),(9,8),(10,9),(1,10)
ON DUPLICATE KEY UPDATE membre_id = VALUES(membre_id);

