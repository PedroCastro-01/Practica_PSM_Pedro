# Ahorcado v1.1 — Registro de pruebas funcionales y de regresión

**Alumno:** Pedro Antonio Castro Julián  
**Incremento:** E3 (v1.1)  
**Issue:** #9  
**Fecha:** 18/12/2026  
**Método:** pruebas manuales en Java, mediante Spring Tools for Eclipse.

## A. Pruebas de regresión

| ID | Comprobación | Resultado |
|---|---|---|
| R01 | Ejecutar varias partidas y comprobar la selección aleatoria de palabras. | Superada |
| R02 | Comprobar que los guiones coinciden con la longitud de la palabra. | Superada |
| R03 | Comprobar que el contador comienza en 0/6 y el dibujo está vacío. | Superada |
| R04 | Introducir una letra correcta y comprobar que no aumenta el contador. | Superada |
| R05 | Comprobar que se revelan todas las apariciones de una misma letra. | Superada |
| R06 | Introducir una letra incorrecta y comprobar que aumenta el contador. | Superada |
| R07 | Comprobar que funcionan las mayúsculas y minúsculas. | Superada |
| R08 | Introducir un número, por ejemplo 5, y comprobar que se rechaza. | Superada |
| R09 | Introducir varias letras, por ejemplo ABC, y comprobar que se rechazan. | Superada |
| R10 | Pulsar Enter sin introducir ningún carácter. | Superada |
| R11 | Ganar una partida sin errores. | Superada |
| R12 | Ganar una partida habiendo cometido errores. | Superada |
| R13 | Perder con seis errores y comprobar el dibujo completo y la revelación de la palabra. | Superada |
| R14 | Volver al menú y comenzar otra partida con los valores reiniciados. | Superada |

## B. Nuevas funcionalidades

| ID | Comprobación | Resultado |
|---|---|---|
| N01 | Comprobar las tres opciones del menú principal. | Superada |
| N02 | Introducir una opción de menú inválida. | Superada |
| N03 | Comprobar que la ventana de palabra secreta aparece en primer plano. | Superada |
| N04 | Comprobar que los caracteres aparecen como asteriscos. | Superada |
| N05 | Rechazar palabras vacías o inferiores a tres letras. | Superada |
| N06 | Rechazar palabras superiores a veinte letras. | Superada |
| N07 | Rechazar números. | Superada |
| N08 | Rechazar espacios internos y símbolos. | Superada |
| N09 | Aceptar palabras válidas en minúsculas, con tildes y con Ñ. | Superada |
| N10 | Comprobar la alternancia de roles entre partidas. | Superada |
| N11 | Comprobar que el marcador comienza en 0-0. | Superada |
| N12 | Asignar un punto al jugador que adivina la palabra. | Superada |
| N13 | Asignar un punto al jugador que propone la palabra cuando el rival pierde. | Superada |
| N14 | Finalizar la competición con resultado 3-0. | Superada |
| N15 | Finalizar la competición con resultado 3-1. | Superada |
| N16 | Finalizar la competición con resultado 3-2. | Superada |
| N17 | Cancelar la competición desde la ventana de palabra secreta y regresar al menú. | Superada |

## C. Control de letras repetidas

| ID | Comprobación | Resultado |
|---|---|---|
| L01 | Repetir una letra incorrecta sin aumentar los errores. | Superada |
| L02 | Repetir una letra correcta sin modificar el estado de la partida. | Superada |
| L03 | Repetir la misma letra usando mayúsculas y minúsculas. | Superada |
| L04 | Comprobar que el registro de letras se reinicia entre partidas. | Superada |

## Resumen

| Bloque | Ejecutadas | Superadas |
|---|---:|---:|
| Regresión | 14 | 14 |
| Nuevas funcionalidades | 17 | 17 |
| Letras repetidas | 4 | 4 |
| **Total** | **35** | **35** |

- Casos no superados en el registro final: 0.
- Tasa de superación: 100 % (35/35).

Las comprobaciones de regresión mantienen las funcionalidades de v1.0, salvo los cambios intencionados del nuevo incremento: las letras repetidas dejan de penalizar y al finalizar una partida se regresa al menú.

Los resultados corresponden a las comprobaciones manuales comunicadas por el alumno; no constituyen una prueba de ausencia absoluta de defectos ni una medición de cobertura de código.

Se utilizó IA como apoyo para estructurar los casos de prueba y documentar los resultados.
