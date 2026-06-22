-- ========================================================
-- CUERDAS
-- ========================================================
INSERT INTO cuerdas (nombre) VALUES ( 'Madera');
INSERT INTO cuerdas (nombre) VALUES ('Metal');
INSERT INTO cuerdas (nombre) VALUES ('Percusión');

-- ========================================================
-- TIPOS DE INSTRUMENTO
-- ========================================================
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (1, 'Oboe');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (1, 'Flautas');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (1, 'Clarinete');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (1, 'Saxofon');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (2, 'Trompetas');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (2, 'Trompas');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (2, 'Trombones');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (2, 'Bombardinos');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (2, 'Tubas');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (3, 'Percusion');
INSERT INTO tipos_instrumento (cuerda_id, nombre) VALUES (3, 'Piano');

-- ========================================================
-- INSTRUMENTOS
-- ========================================================
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Oboe', 1);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Flauta', 2);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Flautin', 2);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Clarinete', 3);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Requinto', 3);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Clarinete Bajo', 3);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Saxofon Soprano', 4);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Saxofon Alto', 4);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Saxofon Tenor', 4);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Saxofon Baritono', 4);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Trompeta', 5);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Fliscorno', 5);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Trompa', 6);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Trombon', 7);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Trombon Bajo', 7);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Bombardino', 8);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Tuba', 9);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Percusion', 10);
INSERT INTO instrumentos (nombre, tipo_instrumento_id) VALUES ('Piano', 11);
-- ========================================================
-- ROLES
-- ========================================================
INSERT INTO roles (name) VALUES ('ROLE_ADMIN');
INSERT INTO roles (name) VALUES ('ROLE_DIRECTOR');
INSERT INTO roles (name) VALUES ('ROLE_USER');


INSERT INTO eventos (titulo, descripcion, fecha, hora_inicio, lugar, tipo_evento)
VALUES
    ('Ensayo General', '', DATE '2025-12-07', TIME '11:00:00', 'Academia', 'ENSAYO'),
    ('Ensayo General', 'Ensayo general antes del concierto', DATE '2025-12-14', TIME '11:00:00', 'Academia', 'ENSAYO'),
    ('Concierto de Navidad', 'Llevar detalle navideño', DATE '2025-12-20', TIME '19:00:00', 'Carpa Municipal', 'ACTO');