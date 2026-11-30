
CREATE USER IF NOT EXISTS 'alumno_java'@'localhost' IDENTIFIED BY 'Duoc2026';
GRANT SELECT, INSERT, UPDATE, DELETE ON verdeurbano.* TO 'alumno_java'@'localhost';