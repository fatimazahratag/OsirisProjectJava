CREATE TABLE IF NOT EXISTS vols (
  id INT AUTO_INCREMENT PRIMARY KEY,
  ad VARCHAR(50),
  aa VARCHAR(50),
  distance DOUBLE
);

CREATE TABLE IF NOT EXISTS demande (
  id INT AUTO_INCREMENT PRIMARY KEY,
  duree DOUBLE,
  fk_vol INT,
  FOREIGN KEY (fk_vol) REFERENCES vols(id)
);

INSERT INTO vols (ad, aa, distance) VALUES
('oujda', 'fes', 300),
('oujda', 'nador', 150),
('casablanca', 'nador', 200);
