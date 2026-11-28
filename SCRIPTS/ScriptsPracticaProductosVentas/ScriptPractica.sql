-- Traer todos los productos que tengan una venta.
	
			
SELECT 
	*
FROM 
	productos pr
INNER JOIN 
	ventas ve ON ve.idProducto = pr.idProducto


-- Traer todos los productos que tengan ventas y la cantidad total de productos vendidos.

SELECT 
	pr.idProducto, pr.nombre, sum(ve.cantidad) as TotalProductosVendidos
FROM 
	productos pr
INNER JOIN 
	ventas ve ON ve.idProducto = pr.idProducto
GROUP BY pr.idProducto, pr.nombre





-- Traer todos los productos (independientemente de si tienen ventas o no) y la suma total ($) vendida por producto.

SELECT 
  	pr.idProducto, pr.nombre, ISNULL(sum(ve.cantidad * pr.precio), 0) as TotalVendidoPorProducto
FROM 
	productos pr
LEFT JOIN 
	ventas ve ON ve.idProducto = pr.idProducto
GROUP BY pr.idProducto, pr.nombre
