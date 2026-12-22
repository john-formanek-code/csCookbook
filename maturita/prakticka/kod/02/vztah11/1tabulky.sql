CREATE TABLE inicialy (
  id        INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  titul     VARCHAR(10),
  jmeno     VARCHAR(30) NOT NULL,
  prijmeni  VARCHAR(30) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE adresy (
  id     INT NOT NULL PRIMARY KEY,
  mesto  VARCHAR(40) NOT NULL,
  ulice  VARCHAR(60),
  FOREIGN KEY (id) REFERENCES inicialy(id)
) ENGINE=InnoDB;

INSERT INTO inicialy VALUES (1, 'Ing.', 'Marin', 'Novák'), (2, 'Mgr.', 'Petra', 'Sobotková');
INSERT INTO adresy VALUES (1, 'Jihlava', 'Dlouhá 1');
