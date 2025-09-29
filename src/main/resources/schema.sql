DROP TABLE IF EXISTS prestamos;

CREATE TABLE prestamos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(10) NOT NULL,
    identificacion_usuario VARCHAR(10) NOT NULL,
    tipo_usuario INTEGER NOT NULL,
    fecha_maxima_devolucion DATE NOT NULL
);