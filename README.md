# EmpresaAmazing

## Descripcion

Este proyecto simula el sistema de gestión de entregas de **Amazing**, una empresa de e-commerce que desea optimizar su logística y cálculo de costos de envío. Está diseñado aplicando **POO** usando **herencia y polimorfismo**, par permitir incorporación futura de nuevos tipos de paquetes y/o transportes.

## Objetivo

Diseñar y modelar un sistema que:

- Registre clientes, pedidos y paquetes.
- Gestione transportes de diferentes tipos.
- Calcule costos de envío y facturación total de los pedidos.

## Elementos principales

### Paquetes

- Ordinarios: agregan un costo fijo de envío.
- Especiales: pagan un porcentaje adicional por entrega rápida y un costo extra según su volumen (más alto si supera 3000 o 5000).

### Pedidos

- Cada pedido tiene un id unico, los datos del cliente y un carrito de paquetes comprados. (Se supone que cada producto que integra el carrito se lo considrea un paquete a entregar y cada paquete tendrá su propio costo de envío).

### Transportes

- Comunes: llevan solo paquetes ordinarios (voluemn < 2000) y tienen un límite máximo de paquetes.
- Utilitarios: transportan ordinarios y especiales; cobran un adicional si llevan más de 10 paquetes.
- Camiones: solo transportan paquetes especiales de volumen > 2000; cobran un adicional por cada paquete.

### Funciones que debe soportar el sistema

1. Crear la empresa **Amazing** (con su número de CUIT).
2. Registrar nuevos pedidos de clientes.
3. Agregar o eliminar productos del carrito de un cliente.
4. Calcular el monto total a pagar por un pedido.
5. Agregar nuevos transportes a la empresa.
6. Solicitar la carga de un transporte segun su capacidad.
7. Obtener un listado de paquetes asignados a un transporte.
8. Calcular el costo del viaje que paga la empresa.
9. Calcular la facturación total de los pedidos registrados.
10. Lista los paquetes no entregados, indicando a que cliente pertenecen.
