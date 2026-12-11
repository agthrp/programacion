-- sql/init.sql
CREATE DATABASE IF NOT EXISTS FitLife;
USE FitLife;

CREATE TABLE Socios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    cuota DECIMAL(5,2) NOT NULL,
    meses_alta INT NOT NULL
);

-- Datos iniciales
INSERT INTO Socios (nombre, cuota, meses_alta) VALUES 
('Ana Garcia', 35.00, 12), 
('Luis Perez', 40.00, 2), 
('Marta Gomez', 35.00, 24),
('Carlos Ruiz', 40.00, 6);

-- Procedimiento Almacenado: Rebaja la cuota a los socios con más de X meses
DELIMITER //
CREATE PROCEDURE premiar_fidelidad(IN p_meses INT, IN p_rebaja DECIMAL(5,2))
BEGIN
    UPDATE Socios SET cuota = cuota - p_rebaja WHERE meses_alta >= p_meses;
END //
DELIMITER ;