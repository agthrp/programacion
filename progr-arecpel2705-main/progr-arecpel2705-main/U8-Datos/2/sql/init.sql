-- sql/init.sql
CREATE DATABASE IF NOT EXISTS RentACar;
USE RentACar;

CREATE TABLE Vehiculos (
 id INT AUTO_INCREMENT PRIMARY KEY,
 marca VARCHAR(50) NOT NULL,
 modelo VARCHAR(50) NOT NULL,
 precio_dia DECIMAL(5,2) NOT NULL,
 kilometraje INT NOT NULL
);

-- =================================================================
-- PROCEDIMIENTO 1: Solo Entrada (IN) - El que ya teníamos
-- =================================================================
DELIMITER //
CREATE PROCEDURE registrar_devolucion(IN p_id INT, IN p_kms_ruta INT)
BEGIN
    UPDATE Vehiculos 
    SET kilometraje = kilometraje + p_kms_ruta 
    WHERE id = p_id;
END //
DELIMITER ;

-- =================================================================
-- PROCEDIMIENTO 2: Entrada y Salida (IN y OUT)
-- Recibe una marca y devuelve cuántos coches hay y la suma de sus precios
-- =================================================================
DELIMITER //
CREATE PROCEDURE analisis_marca(IN p_marca VARCHAR(50), OUT p_total_coches INT, OUT p_ingreso_potencial DECIMAL(7,2))
BEGIN
    -- Usamos IFNULL por si la marca no existe, que devuelva 0 y no un error
    SELECT COUNT(*), IFNULL(SUM(precio_dia), 0) 
    INTO p_total_coches, p_ingreso_potencial 
    FROM Vehiculos 
    WHERE marca = p_marca;
END //
DELIMITER ;

-- =================================================================
-- PROCEDIMIENTO 3: Solo Entrada (IN) - Actualización Masiva
-- Aplica una penalización de precio a todos los coches que superen X kilómetros
-- =================================================================
DELIMITER //
CREATE PROCEDURE penalizar_kilometraje(IN p_limite_kms INT, IN p_penalizacion DECIMAL(5,2))
BEGIN
    UPDATE Vehiculos 
    SET precio_dia = precio_dia - p_penalizacion 
    WHERE kilometraje > p_limite_kms;
END //
DELIMITER ;

-- =================================================================
-- PROCEDIMIENTO 4: Entrada y Salida Múltiple (IN y OUT)
-- Busca un coche por su ID y extrae sus datos a variables separadas
-- =================================================================
DELIMITER //
CREATE PROCEDURE consultar_vehiculo(IN p_id INT, OUT p_marca VARCHAR(50), OUT p_modelo VARCHAR(50), OUT p_precio DECIMAL(5,2))
BEGIN
    SELECT marca, modelo, precio_dia 
    INTO p_marca, p_modelo, p_precio 
    FROM Vehiculos 
    WHERE id = p_id;
END //
DELIMITER ;