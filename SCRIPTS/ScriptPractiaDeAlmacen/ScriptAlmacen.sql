
CREATE DATABASE CastoresPracticaAlmacen

USE CastoresPracticaAlmacen

CREATE TABLE Productos(
	
	idProducto INT PRIMARY KEY IDENTITY(1,1) 
	, nombre VARCHAR(100)
	, precio DECIMAL(18,2)
	, cantidad INT
	, activo BIT
)

CREATE TABLE Roles(

	idRol INT PRIMARY KEY IDENTITY(1,1) 
	, nombre VARCHAR(20)
)


CREATE TABLE Usuarios(
	
	idUsuario INT PRIMARY KEY IDENTITY(1,1)
	, nombre VARCHAR(100)
	, correo VARCHAR(50) UNIQUE
	, contrasena VARCHAR(255)
	, idRol INT
	, estatus BIT
	, CONSTRAINT FK_Rol FOREIGN KEY (idRol) REFERENCES Roles(idRol)
)

CREATE TABLE Historial(
	
	idHistorial INT PRIMARY KEY IDENTITY(1,1)
	, tipoMovimiento VARCHAR(10)
	, idProducto INT 
	, idUsuario INT 
	, cantidad INT
	, fechaOcurrencia DATETIME
	, CONSTRAINT FK_Producto FOREIGN KEY (idProducto) REFERENCES Productos (idProducto)
	, CONSTRAINT FK_Usuario FOREIGN KEY (idUsuario) REFERENCES Usuarios (idUsuario)
)



INSERT INTO Roles(nombre) values ('Administrador'), ('Almacenista')

INSERT INTO Usuarios(nombre, correo, contrasena, idRol, estatus) values ('Emiliano Herrera', 'emi@gmail.com', CONVERT(VARCHAR(64), HASHBYTES('SHA2_256', 'gatitos12'), 2), 1, 1)

INSERT INTO Usuarios(nombre, correo, contrasena, idRol, estatus) values ('Ramon Lopez', 'ram@gmail.com', CONVERT(VARCHAR(64), HASHBYTES('SHA2_256', 'caballo1'), 2), 2, 1)




