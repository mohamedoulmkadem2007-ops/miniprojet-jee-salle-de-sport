USE fightclub_tp;

ALTER TABLE abonnement
  MODIFY COLUMN type VARCHAR(60) NOT NULL;
