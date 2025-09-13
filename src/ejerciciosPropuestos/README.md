# Ejercicios Propuestos - Clase 2

Estos ejercicios te ayudarán a afianzar tu dominio sobre las estructuras condicionales.

### Ejercicio 1: Mejora de Calificación de Notas

**Objetivo:** Modificar el programa de "Calificación de Notas" para que la validación de la nota sea lo primero que haga.

**Requisitos:**
1.  Pide al usuario una nota.
2.  Usa un primer `if` para comprobar si la nota está fuera del rango válido (0 a 100). Si lo está, imprime "Error: La nota debe estar entre 0 y 100." y el programa debe terminar.
3.  Si la nota es válida, entonces y solo entonces, procede a clasificarla en "Sobresaliente", "Notable", "Aprobado" o "Suspenso" usando una estructura `if-else if-else` anidada dentro del `else` del primer `if`.

### Ejercicio 2: Login Mejorado

**Objetivo:** Crear un sistema de login simple que dé mensajes de error específicos.

**Requisitos:**
1.  Define dos variables `String` al principio de tu código: `usuarioCorrecto` y `contrasenaCorrecta`. Asígnales los valores que quieras (ej: "admin", "Claro123").
2.  Pide al usuario que ingrese su nombre de usuario.
3.  Pide al usuario que ingrese su contraseña.
4.  Usa condicionales anidados o una estructura `if-else if-else` para verificar lo siguiente:
    * Si el **usuario y la contraseña** son correctos, muestra "¡Acceso concedido!".
    * Si el **usuario es correcto pero la contraseña es incorrecta**, muestra "Error: Contraseña incorrecta.".
    * Si el **usuario es incorrecto**, muestra "Error: Usuario no encontrado.".