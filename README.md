# Ejercicio 2.1.1 - Configuración Inicial de la Aplicación
## Contexto del Problema
- Una aplicación modular necesita cargar propiedades de configuración desde un archivo maestro al inicio de su ejecución. Si diferentes componentes crearan sus propias instancias del lector de configuración, se desperdiciarían recursos de E/S y se podrían generar valores inconsistentes en memoria.
## Objetivo
- Comprender cómo restringir la instanciación de una clase a una única copia global accesible para toda la aplicación.
### Requisitos funcionales:
* Permitir cargar parámetros de configuración clave-valor una sola vez al arrancar el sistema.
* Proveer un mecanismo de consulta global para que cualquier parte de la aplicación pueda leer un parámetro a partir de su clave.
### Restricciones técnicas:
* La clase debe poseer un constructor privado para impedir la creación de objetos mediante el operador de instanciación estándar.
* Debe incluir un método estático de acceso público que devuelva siempre la misma referencia única al objeto de configuración.
# Salida por Consola
<img width="1272" height="275" alt="Captura de pantalla 2026-10-10 213108" src="https://github.com/user-attachments/assets/938e4047-c9c2-486d-9c23-57da12ef6124" />
