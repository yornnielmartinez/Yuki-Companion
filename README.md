# Yuki Companion

Compañera amistosa para **Minecraft Java 1.12.2 + Forge 14.23.5.2860**. Proyecto inicial, sin servicios de IA ni consumo de créditos externos.

## Primera versión (0.1.0)
- Invócala con /yuki summon.
- Te sigue automáticamente y tiene salud mejorada.
- Clic derecho para conversar; clic derecho agachado para cambiar entre modos.
- Modos iniciales: seguir, quedarse, buscar madera (experimental) y minería (experimental).
- Mensajes sencillos integrados; no requiere API, cuenta ni claves.

## Compilar
Requiere Java 8 y Gradle 4.10.3. Ejecuta: gradle --no-daemon clean build

El JAR queda en build/libs/. GitHub Actions compila en cada push a main y publica el JAR como artifact de la ejecución.

## Instalar
1. Instala Minecraft Java 1.12.2 y Forge 14.23.5.2860.
2. Descarga el artifact Yuki-Companion-1.12.2 en Actions.
3. Copia el JAR a la carpeta .minecraft/mods.

## Estado honesto
Esta es una base jugable temprana: seguimiento e interacción están implementados. La búsqueda real de madera/minería y el modelo/textura anime personalizados todavía no están implementados; los dos modos aparecen como experimentales. No se conecta a servicios de IA ni gasta créditos.
