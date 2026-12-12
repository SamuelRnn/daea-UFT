-- INSERCION DE DATOS - UN FINDE TRANQUI

USE bdunfindetranqui;

-- Tablas simples
-- CATEGORIA
INSERT INTO categoria(nombre, estado) VALUES
('Vino', 1),
('Pisco', 1),
('Ron', 1),
('Whisky', 1),
('Gin', 1),
('Vodka', 1),
('Cerveza', 1),
('Gaseosas y aguas', 1),
('Espumantes', 0);

-- MARCA
INSERT INTO marca(nombre, estado) VALUES
('Santiago Queirolo', 1),
('Intipalka', 1),
('Cuatro Gallos', 1),
('Tabernero', 1),
('Cartavio', 1),
('Flor de Caña', 1),
('Johnnie Walker', 1),
('Bombay', 1),
('Tanqueray', 1),
('Smirnoff', 1),
('Pilsen Callao', 1),
('Cusqueña', 1),
('Inca Kola', 1),
('San Luis', 1),
('Pampero', 1);

-- TIPODOCUMENTO
INSERT INTO tipodocumento(nombre, estado) VALUES
('DNI', 1),
('RUC', 1),
('Carné de Extranjería', 1),
('Pasaporte', 1);

-- DISTRITO
INSERT INTO distrito(nombre, estado) VALUES
('Ancón', 1),
('Ate', 1),
('Barranco', 1),
('Breña', 1),
('Carabayllo', 1),
('Chaclacayo', 1),
('Chorrillos', 1),
('Cieneguilla', 1),
('Comas', 1),
('El Agustino', 1),
('Independencia', 1),
('Jesús María', 1),
('La Molina', 1),
('La Victoria', 1),
('Lima', 1),
('Lince', 1),
('Los Olivos', 1),
('Lurigancho', 1),
('Lurín', 1),
('Magdalena del Mar', 1),
('Miraflores', 1),
('Pachacámac', 1),
('Pucusana', 1),
('Pueblo Libre', 1),
('Puente Piedra', 1),
('Punta Hermosa', 1),
('Punta Negra', 1),
('Rímac', 1),
('San Bartolo', 1),
('San Borja', 1),
('San Isidro', 1),
('San Juan de Lurigancho', 1),
('San Juan de Miraflores', 1),
('San Luis', 1),
('San Martín de Porres', 1),
('San Miguel', 1),
('Santa Anita', 1),
('Santa María del Mar', 1),
('Santa Rosa', 1),
('Santiago de Surco', 1),
('Surquillo', 1),
('Villa El Salvador', 1),
('Villa María del Triunfo', 1),
('Callao', 1),
('Bellavista', 1),
('Carmen de La Legua-Reynoso', 1),
('La Perla', 1),
('La Punta', 1),
('Ventanilla', 1);


-- ROL
-- Roles adaptados a los procesos de UFT: administracion, compras y ventas.
INSERT INTO rol(nombre, estado) VALUES
( 'Administrador', 1),
('Encargado de compras', 1),
('Vendedor', 1);

-- CANALVENTA
INSERT INTO canalventa(nombre, estado) VALUES
('WhatsApp', 1),
('Rappi', 1);

-- FORMAPAGO
INSERT INTO formapago(nombre, estado) VALUES
('Yape', 1),
('Plin', 1),
('Efectivo', 1),
('Transferencia bancaria', 1),
('Contra entrega', 1);

-- TIPOCOMPROBANTE
INSERT INTO tipocomprobante(nombre, estado) VALUES
('Factura', 1),
('Boleta', 1),
('Guía de remisión', 1),
('Otro', 1);


-- Tablas cruzadas
-- PROVEEDOR
INSERT INTO proveedor(razon_social, ruc, nombre_contacto, telefono, correo, direccion, estado) VALUES
('Makro Supermayorista', NULL, 'Atención mayorista', '014000000', 'mayorista@makro-demo.pe', 'Av. Industrial 1, Lima', 1),
('Distribuidora Andina de Bebidas S.A.C.', '20999999901', 'Carlos Mendoza', '987654302', 'pedidos@andina-demo.pe', 'Av. Argentina 2450, Lima', 1),
('Comercial La Cava S.R.L.', '20999999902', 'Jorge Paredes', '987654304', 'contacto@lacava-demo.pe', 'Jr. Ayacucho 1069, Cercado de Lima', 1),
('Importaciones Premium Perú S.A.C.', '20999999903', 'Lucía Salazar', '987654303', 'comercial@premium-demo.pe', 'Av. Javier Prado Este 4200, Surco', 1),
('Bodega Santa Rosa S.A.C.', '20999999904', 'María Fernanda Rojas', '987654301', 'ventas@santarosa-demo.pe', 'Calle Las Begonias 350, San Isidro', 0),
('Distribuidora El Buen Precio S.A.C.', '20999999905', 'Roberto Vargas', '987654305', 'ventas@buenprecio-demo.pe', 'Av. Venezuela 1250, Breña', 1),
('Comercializadora Los Andes S.A.C.', '20999999906', 'Fernando Torres', '987654306', 'pedidos@losandes-demo.pe', 'Av. Colonial 1800, Lima', 1),
('Importadora Selecta del Perú S.A.C.', '20999999907', 'Patricia Rojas', '987654307', 'contacto@selecta-demo.pe', 'Av. Aviación 3200, San Borja', 1),
('Distribuciones del Norte S.R.L.', '20999999908', 'Miguel Castro', '987654308', 'ventas@norte-demo.pe', 'Jr. Ica 450, Cercado de Lima', 1),
('Comercializadora San Martín S.A.C.', '20999999909', 'Andrea Mendoza', '987654309', 'comercial@sanmartin-demo.pe', 'Av. Próceres 850, San Juan de Lurigancho', 1);

-- CLIENTE

INSERT INTO cliente(nombre, documento, direccion, referencia, telefono, correo, estado, distrito_codigo, tipodocumento_codigo) VALUES
('Juan Pérez Quispe', '70000001', 'Calle Comercial 201 - Breña', 'Cerca del parque', '999200001', 'juan.demo@uft.pe', 1, 4, 1),
('María López Ramos', '70000002', 'Calle Comercial 202 - Cercado de Lima', 'Frente a una farmacia', '999200002', 'maria.demo@uft.pe', 1, 15, 1),
('Eventos Miraflores S.A.C.', '20999999910', 'Av. Larco 450 - Miraflores', 'Local comercial', '999200003', 'eventos.demo@uft.pe', 1, 21, 2),
('Carlos Huamán Torres', '70000003', 'Calle Comercial 204 - Breña', 'Cerca del parque', '999200004', 'carlos.demo@uft.pe', 1, 4, 1),
('Lucía Fernández Díaz', '70000004', 'Calle Comercial 205 - San Isidro', 'Edificio de oficinas', '999200005', 'lucia.demo@uft.pe', 1, 31, 1),
('Roberto Salazar Medina', '70000005', 'Av. Los Próceres 520 - Santiago de Surco', 'Frente al parque principal', '999200006', 'roberto.demo@uft.pe', 1, 40, 1),
('Andrea Castro Rojas', '70000006', 'Jr. Los Pinos 320 - San Miguel', 'Casa de dos pisos', '999200007', 'andrea.demo@uft.pe', 1, 36, 1),
('Distribuciones El Buen Brindis S.A.C.', '20999999911', 'Av. Separadora Industrial 850 - Ate', 'Almacén principal', '999200008', 'pedidos@buenbrindis-demo.pe', 1, 2, 2),
('Miguel Torres Paredes', '70000007', 'Calle Las Flores 145 - Pueblo Libre', 'A media cuadra del colegio', '999200009', 'miguel.demo@uft.pe', 1, 24, 1),
('Patricia Vega Huamán', '70000008', 'Av. Universitaria 1200 - Comas', 'Frente al mercado', '999200010', 'patricia.demo@uft.pe', 1, 9, 1),
('Comercial Los Andes S.A.C.', '20999999912', 'Av. Los Ruiseñores 450 - Santa Anita', 'Local comercial', '999200011', 'contacto@losandes-demo.pe', 1, 37, 2),
('Fernando Acosta Ruiz', '70000009', 'Av. Huaylas 780 - Chorrillos', 'Cerca de la municipalidad', '999200012', 'fernando.demo@uft.pe', 1, 7, 1),
('Paola Navarro Silva', '70000010', 'Jr. Las Palmeras 220 - Los Olivos', 'Frente a una bodega', '999200013', 'paola.demo@uft.pe', 1, 17, 1),
('Importaciones Premium del Perú S.A.C.', '20999999913', 'Av. La Molina 1500 - La Molina', 'Oficina administrativa', '999200014', 'ventas@premium-demo.pe', 1, 13, 2),
('Diego Herrera Mendoza', '70000011', 'Av. Sáenz Peña 350 - Callao', 'Cerca de la plaza', '999200015', 'diego.demo@uft.pe', 1, 44, 1);

-- EMPLEADO
INSERT INTO empleado(nombre, apellido_paterno, apellido_materno, documento, direccion, telefono, correo, usuario, clave, estado, tipodocumento_codigo, rol_codigo) VALUES
('Carlos', 'García', 'Mendoza', '71000001', 'Dirección de prueba, Breña', '014000001', 'admin@uft.pe', 'admin', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 1),
('Luis', 'Torres', 'Vargas', '71000002', 'Dirección de prueba, Breña', '014000002', 'vendedor@uft.pe', 'vendedor', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 3),
('Lucía', 'Medina', 'Ramos', '71000003', 'Dirección de prueba, Breña', '014000003', 'compras@uft.pe', 'compras', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 2),
('Mariana', 'Rojas', 'Castillo', '71000004', 'Av. Brasil 1250 - Breña', '014000004', 'mariana.rojas@uft.pe', 'mrojas', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 3),
('Jorge', 'Paredes', 'Salazar', '71000005', 'Jr. Huancayo 350 - Cercado de Lima', '014000005', 'jorge.paredes@uft.pe', 'jparedes', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 2),
('Andrea', 'Mendoza', 'Vargas', '71000006', 'Av. Venezuela 850 - Breña', '014000006', 'andrea.mendoza@uft.pe', 'amendoza', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 3),
('Ricardo', 'Flores', 'Gutiérrez', '71000007', 'Av. La Marina 1200 - San Miguel', '014000007', 'ricardo.flores@uft.pe', 'rflores', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 2),
('Patricia', 'Vargas', 'López', '71000008', 'Av. Javier Prado 450 - San Isidro', '014000008', 'patricia.vargas@uft.pe', 'pvargas', '$2a$10$3YC3BW8vuZ5exHACXCRbGuYRi9oM.4CHV6UsdPK7X4RGmWwb0Kfhq', 1, 1, 3);

-- PRODUCTO

INSERT INTO producto(nombre, descripcion, capacidad, presentacion, precio, stock, stock_minimo, estado, marca_codigo, categoria_codigo) VALUES
('Vino Borgoña', 'Vino Borgoña', '750 ml', 'Botella', 22.00, 27, 10, 1, 1, 1),
('Vino Malbec', 'Vino Malbec', '750 ml', 'Botella', 45.00, 10, 6, 1, 2, 1),
('Pisco Quebranta', 'Pisco Quebranta', '700 ml', 'Botella', 39.90, 10, 6, 1, 3, 2),
('Pisco Acholado', 'Pisco Acholado', '700 ml', 'Botella', 35.00, 10, 6, 1, 4, 2),
('Ron Black', 'Ron Black', '750 ml', 'Botella', 32.00, 9, 8, 1, 5, 3),
('Ron 7 Años', 'Ron 7 Años', '750 ml', 'Botella', 69.90, 5, 4, 1, 6, 3),
('Whisky Red Label', 'Whisky Red Label', '750 ml', 'Botella', 75.00, 9, 5, 1, 7, 4),
('Whisky Black Label', 'Whisky Black Label', '750 ml', 'Botella', 139.90, 6, 3, 1, 7, 4),
('Gin Bombay Sapphire', 'Gin Bombay Sapphire', '750 ml', 'Botella', 120.00, 4, 3, 1, 8, 5),
('Gin London Dry', 'Gin London Dry', '750 ml', 'Botella', 100.00, 4, 3, 1, 9, 5),
('Vodka', 'Vodka', '750 ml', 'Botella', 39.90, 8, 6, 1, 10, 6),
('Cerveza Pilsen Callao lata 355 ml', 'Cerveza en lata', '355 ml', 'Pack x 6', 27.00, 17, 10, 1, 11, 7),
('Cerveza Cusqueña Dorada lata 355 ml', 'Cerveza en lata', '355 ml', 'Pack x 6', 30.00, 16, 10, 1, 12, 7),
('Gaseosa Inca Kola 500 ml', 'Gaseosa', '500 ml', 'Pack x 12', 30.00, 8, 5, 1, 13, 8),
('Agua sin gas 625 ml', 'Agua sin gas', '625 ml', 'Pack x 15', 18.00, 4, 5, 1, 14, 8),
('Ron Añejo', 'Ron Añejo', '750 ml', 'Botella', 45.00, 0, 4, 0, 15, 3);

-- LOG_SISTEMA

INSERT INTO log_sistema(empleado_codigo, accion, tabla_afectada, fecha) VALUES
(1, 'INICIO DE SESIÓN', 'empleado', '2026-11-01 08:15:00'),
(2, 'REGISTRAR', 'cliente', '2026-11-02 09:26:00'),
(3, 'REGISTRAR', 'compra', '2026-11-03 10:37:00'),
(3, 'REGISTRAR', 'detallecompra', '2026-11-03 10:40:00'),
(2, 'ACTUALIZAR', 'producto', '2026-11-04 11:48:00'),
(2, 'REGISTRAR', 'venta', '2026-11-06 12:59:00'),
(2, 'REGISTRAR', 'detalleventa', '2026-11-06 13:05:00'),
(1, 'CONSULTAR', 'compra', '2026-11-07 14:10:00'),
(2, 'ANULAR', 'venta', '2026-11-08 08:21:00'),
(1, 'CERRAR SESIÓN', 'empleado', '2026-11-08 09:32:00'),
(1, 'INICIO DE SESIÓN', 'empleado', '2026-11-10 10:43:00'),
(3, 'REGISTRAR', 'proveedor', '2026-11-12 11:54:00'),
(3, 'ACTUALIZAR', 'producto', '2026-11-14 13:05:00'),
(2, 'CONSULTAR', 'venta', '2026-11-16 13:16:00'),
(3, 'REGISTRAR', 'compra', '2026-11-20 08:27:00'),
(3, 'REGISTRAR', 'detallecompra', '2026-11-20 08:30:00'),
(2, 'ACTUALIZAR', 'cliente', '2026-11-24 09:38:00'),
(2, 'REGISTRAR', 'venta', '2026-11-28 10:49:00'),
(2, 'REGISTRAR', 'detalleventa', '2026-11-28 10:55:00'),
(1, 'CERRAR SESIÓN', 'empleado', '2026-12-01 12:00:00');

-- COMPRAS (MAESTRO)

INSERT INTO compra(fecha, serie, numero, subtotal, igv, total, observacion, estado, proveedor_codigo, empleado_codigo, tipocomprobante_codigo) VALUES
('2026-11-02 10:00:00', 'F045', '00012831', 1354.00, 243.72, 1597.72, NULL, 1, 1, 3, 1),
('2026-11-03 10:00:00', 'F001', '00004512', 1038.00, 186.84, 1224.84, NULL, 1, 2, 3, 1),
('2026-11-05 10:00:00', 'F002', '00000987', 2584.00, 465.12, 3049.12, 'Pedido de importados para campaña de fin de mes', 1, 4, 3, 1),
('2026-11-10 10:00:00', 'B003', '00021145', 612.00, 110.16, 722.16, NULL, 1, 3, 3, 2),
('2026-11-20 10:00:00', 'F045', '00013502', 494.00, 88.92, 582.92, 'Reposición de cervezas y gaseosas', 1, 1, 3, 1),
('2026-11-22 09:30:00', 'F001', '00004513', 700.00, 126.00, 826.00, 'Reposición de vinos y piscos', 1, 2, 3, 1),
('2026-11-23 11:00:00', 'F003', '00001001', 900.00, 162.00, 1062.00, 'Reposición de rones y bebidas', 1, 3, 3, 1),
('2026-11-24 10:15:00', 'F002', '00000988', 1500.00, 270.00, 1770.00, 'Adquisición de whiskies y gin', 1, 4, 3, 1),
('2026-11-25 12:00:00', 'F001', '00000001', 1100.00, 198.00, 1298.00, 'Reposición de cervezas y gaseosas', 1, 6, 3, 1),
('2026-11-26 09:45:00', 'B001', '00000001', 580.00, 104.40, 684.40, 'Compra de agua y bebidas', 1, 7, 3, 2),
('2026-11-27 14:00:00', 'F001', '00000002', 1200.00, 216.00, 1416.00, 'Reposición de vinos y piscos', 1, 8, 3, 1),
('2026-11-28 10:30:00', 'F001', '00000003', 1600.00, 288.00, 1888.00, 'Compra variada de licores', 1, 9, 3, 1);

INSERT INTO detallecompra(cantidad, precio, subtotal, compra_codigo, producto_codigo) VALUES
(24, 16.50, 396.00, 1, 1),
(12, 24.00, 288.00, 1, 5),
(10, 21.00, 210.00, 1, 12),
(10, 23.50, 235.00, 1, 13),
(6, 24.00, 144.00, 1, 14),
(6, 13.50, 81.00, 1, 15),
(12, 30.00, 360.00, 2, 3),
(12, 26.50, 318.00, 2, 4),
(12, 30.00, 360.00, 2, 11),
(6, 54.00, 324.00, 3, 6),
(10, 58.00, 580.00, 3, 7),
(6, 110.00, 660.00, 3, 8),
(6, 92.00, 552.00, 3, 9),
(6, 78.00, 468.00, 3, 10),
(12, 34.00, 408.00, 4, 2),
(12, 17.00, 204.00, 4, 1),
(10, 21.00, 210.00, 5, 12),
(8, 23.50, 188.00, 5, 13),
(4, 24.00, 96.00, 5, 14),
(20, 20.00, 400.00, 6, 1),
(10, 30.00, 300.00, 6, 3),
(15, 24.00, 360.00, 7, 5),
(10, 54.00, 540.00, 7, 6),
(10, 58.00, 580.00, 8, 7),
(5, 110.00, 550.00, 8, 8),
(4, 92.50, 370.00, 8, 9),
(20, 30.00, 600.00, 9, 11),
(20, 25.00, 500.00, 9, 12),
(20, 15.00, 300.00, 10, 15),
(10, 28.00, 280.00, 10, 14),
(20, 20.00, 400.00, 11, 1),
(10, 35.00, 350.00, 11, 2),
(15, 30.00, 450.00, 11, 3),
(10, 24.00, 240.00, 12, 5),
(10, 54.00, 540.00, 12, 6),
(10, 58.00, 580.00, 12, 7),
(10, 24.00, 240.00, 12, 11);

-- Maestro y detalle: ventas

INSERT INTO venta(fecha, serie, numero, direccion_entrega, referencia_entrega, subtotal, igv, total, observacion, estado, motivo_anulacion, cliente_codigo, distrito_codigo, empleado_codigo, canalventa_codigo, formapago_codigo) VALUES
('2026-11-06 20:15:00', 'B001', '00000001', 'Calle Comercial 201 - Breña', 'Cerca del parque', 93.05, 16.75, 109.80, 'Delivery a Breña', 1, NULL, 1, 4, 2, 1, 1),
('2026-11-07 22:40:00', 'B001', '00000002', 'Calle Comercial 202 - Cercado de Lima', NULL, 109.32, 19.68, 129.00, NULL, 1, NULL, 2, 15, 2, 2, 3),
('2026-11-08 18:05:00', 'B001', '00000003', 'Dirección de prueba - Miraflores', NULL, 538.64, 96.96, 635.60, 'Pedido para evento corporativo', 1, NULL, 3, 21, 1, 1, 4),
('2026-11-13 23:10:00', 'B001', '00000004', 'Dirección de prueba - Breña', NULL, 106.78, 19.22, 126.00, NULL, 1, NULL, 7, 4, 2, 1, 5),
('2026-11-14 21:30:00', 'B001', '00000005', 'Calle Comercial 204 - Breña', NULL, 118.56, 21.34, 139.90, NULL, 0, 'Cliente no estaba en su domicilio', 4, 4, 2, 1, 1),
('2026-11-21 19:45:00', 'B001', '00000006', 'Dirección de prueba - Breña', 'Entregar en recepción', 162.71, 29.29, 192.00, 'Entregar en recepción', 1, NULL, 6, 4, 2, 1, 2),
('2026-11-28 22:20:00', 'B001', '00000007', 'Calle Comercial 205 - San Isidro', NULL, 141.44, 25.46, 166.90, NULL, 1, NULL, 5, 31, 1, 2, 4),
('2026-11-29 20:50:00', 'B001', '00000008', 'Dirección de prueba - Cercado de Lima', NULL, 132.20, 23.80, 156.00, NULL, 1, NULL, 8, 15, 2, 1, 3),
('2026-11-30 19:30:00', 'B001', '00000009', 'Calle Las Flores 145 - Pueblo Libre', 'A media cuadra del colegio', 60.17, 10.83, 71.00, 'Pedido por WhatsApp', 1, NULL, 9, 24, 2, 1, 1),
('2026-12-01 20:10:00', 'B001', '00000010', 'Av. Universitaria 1200 - Comas', 'Frente al mercado', 114.41, 20.59, 135.00, NULL, 1, NULL, 10, 9, 2, 2, 3);

-- DETALLEVENTA

INSERT INTO detalleventa(cantidad, precio, subtotal, venta_codigo, producto_codigo) VALUES
(2, 39.90, 79.80, 1, 3),
(1, 30.00, 30.00, 1, 14),
(1, 75.00, 75.00, 2, 7),
(2, 27.00, 54.00, 2, 12),
(2, 120.00, 240.00, 3, 9),
(2, 100.00, 200.00, 3, 10),
(4, 39.90, 159.60, 3, 11),
(2, 18.00, 36.00, 3, 15),
(3, 32.00, 96.00, 4, 5),
(1, 30.00, 30.00, 4, 14),
(1, 139.90, 139.90, 5, 8),
(6, 22.00, 132.00, 6, 1),
(2, 30.00, 60.00, 6, 13),
(1, 69.90, 69.90, 7, 6),
(2, 35.00, 70.00, 7, 4),
(1, 27.00, 27.00, 7, 12),
(2, 45.00, 90.00, 8, 2),
(3, 22.00, 66.00, 8, 1),
(2, 22.00, 44.00, 9, 1),
(1, 27.00, 27.00, 9, 12),
(1, 75.00, 75.00, 10, 7),
(2, 30.00, 60.00, 10, 14);


-- Consultas para verificar los datos insertados
SELECT * FROM categoria;
SELECT * FROM marca;
SELECT * FROM tipodocumento;
SELECT * FROM distrito;
SELECT * FROM rol;
SELECT * FROM canalventa;
SELECT * FROM formapago;
SELECT * FROM tipocomprobante;
SELECT * FROM proveedor;
SELECT * FROM cliente;
SELECT * FROM empleado;
SELECT * FROM producto;
SELECT * FROM log_sistema;
SELECT * FROM compra;
SELECT * FROM detallecompra;
SELECT * FROM venta;
SELECT * FROM detalleventa;
