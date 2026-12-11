-- Ejecutar dentro de unicomida_db, después de schema.sql

INSERT INTO usuario (nombre, correo, rol) VALUES
('Leonardo Arellan', 'leonardo@utp.edu.pe', 'ESTUDIANTE'),
('Docente Prueba', 'docente@utp.edu.pe', 'DOCENTE'),
('Cajero Comedor', 'caja@utp.edu.pe', 'CAJERO'),
('Admin UniComida', 'admin@utp.edu.pe', 'ADMIN')
ON CONFLICT (correo) DO UPDATE SET nombre = EXCLUDED.nombre;

INSERT INTO producto (nombre, precio, stock) VALUES
('Lomo Saltado Criollo', 12.50, 18),
('Ají de Gallina', 11.00, 12),
('Ceviche Clásico', 14.00, 9),
('Chicha Morada 500ml', 3.50, 30)
ON CONFLICT (nombre) DO UPDATE SET precio = EXCLUDED.precio, stock = EXCLUDED.stock;