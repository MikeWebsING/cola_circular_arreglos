# 🔄 Implementación de Cola Circular Simple con Arreglos

## Objetivo del Proyecto
El objetivo principal de este proyecto es demostrar la implementación de una **Cola Circular Simple** utilizando un **arreglo (array)** como su base de almacenamiento. Se busca ilustrar cómo los elementos se encolan por el final y se desencolan por el frente, gestionando los índices de forma circular para optimizar el uso del espacio.

## Descripción General
Este programa de consola simula un sistema de gestión donde los elementos se organizan en una cola circular. A diferencia de una cola lineal, la cola circular permite que el último elemento se conecte lógicamente con el primero, creando un ciclo. Las operaciones disponibles incluyen:
- **Encolar:** Agrega un nuevo elemento al final de la cola circular.
- **Desencolar:** Elimina y devuelve el elemento que se encuentra al frente de la cola circular.
- **Consultar Elementos:** Muestra el contenido actual de la cola, permitiendo iniciar la consulta desde un elemento específico.
- **Verificar estado:** Comprueba si la cola está vacía o llena.

Este proyecto es un ejemplo de cómo los arreglos pueden ser utilizados para implementar estructuras de datos dinámicas, superando algunas de las limitaciones de los arreglos lineales tradicionales mediante la circularidad.

## Estructura de Datos Principal
- **Cola Circular Simple:** Implementada sobre un arreglo de tamaño fijo. Los índices de frente y final se gestionan de forma circular utilizando el operador módulo, lo que permite reutilizar el espacio al principio del arreglo una vez que los elementos del final han sido eliminados.
- **Arreglo (Array):** Utilizado como el contenedor subyacente para almacenar los elementos de la cola, proporcionando acceso indexado y una capacidad predefinida.

## Tecnologías Utilizadas
- **Lenguaje de Programación:** Java
- **Entorno de Desarrollo:** NetBeans

## Instrucciones Básicas para Ejecutar el Proyecto
1.  Abre el proyecto en NetBeans.
2.  Compila el proyecto.
3.  Ejecuta la clase `Main.java` (que contiene el método `main`).
4.  Sigue las opciones del menú en la consola para interactuar con la implementación de la cola circular.