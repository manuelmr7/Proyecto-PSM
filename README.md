# Proyecto-PSM — Juego del ahorcado

Práctica individual de CMEPPS 2026/27 (Universidad de Huelva): medición del software con PSM y PSM-CID aplicada al desarrollo iterativo de un juego del ahorcado en Java (consola).

## Incrementos

| Versión | Alcance | Milestone |
| --- | --- | --- |
| v1.0 | Partida contra el sistema: palabra predefinida con guiones, entrada de letras, máximo 6 fallos con dibujo progresivo, victoria/derrota | E2 |
| v1.1 | Modo 2 jugadores al mejor de 5, alternancia de roles con palabra oculta, letras repetidas sin penalizar, regresión de v1.0 | E3 |

## Medición

- **Process Dashboard (PSP0.1):** tiempos, defectos y tamaño por fase de cada incremento.
- **GitHub:** issues (historias de usuario), milestones, commits y releases `v1.0` y `v1.1`.

## Estructura

​```
docs/            Plan de medición (E1), informe intermedio (E2) e informe final (E4)
docs/medicion/   Exportaciones de Process Dashboard y archivo de medidas (E3)
src/             Código fuente Java (a partir del incremento 1)
​```

## Entregas

| Entrega | Fecha límite | Contenido |
| --- | --- | --- |
| E1 | 6 dic. 2026 | Plan de medición PSM |
| E2 | 15 dic. 2026 | Release v1.0, registros PSP e informe intermedio |
| E3 | 20 dic. 2026 | Release v1.1, registros y archivo estructurado de medidas |
| E4 | 22 dic. 2026 | Informe individual final |

## Compilar y ejecutar

Requisitos: JDK 21 o superior.

**NetBeans:** File → Open Project → carpeta `Ahorcado` → Run (F6).

**Consola:**

    cd Ahorcado/src
    javac -d ../out ahorcado/*.java
    java -cp ../out ahorcado.Main