# DIVINE GOLD — Android Icon Pack

Estética: oro imperial, mármol blanco veteado y azul profundo. Proyecto Android inicial pensado para generar APK desde GitHub Actions o Termux.

## Estado de esta versión
- Versión 0.1.0
- 16 iconos PNG de muestra en 512×512.
- `app/src/main/assets/appfilter.xml` con mapeos de ejemplo para apps comunes.
- Actividad de bienvenida y filtros de tema para varios launchers.
- Workflow de GitHub Actions para compilar APK debug.

**Importante:** esta es una base compilable, no el catálogo final de 200+ iconos. Los launchers interpretan de forma distinta los filtros y nombres de paquetes; será necesario ampliar y probar el `appfilter.xml` con las apps instaladas. El launcher original de Xiaomi/HyperOS normalmente no aplica icon packs estándar de terceros; puede requerir un tema compatible con la app Temas de Xiaomi. No se garantiza compatibilidad universal.

## Compilar en GitHub
1. Sube el contenido de este proyecto a un repositorio GitHub.
2. Abre la pestaña **Actions**.
3. Ejecuta **Build DIVINE GOLD APK** o haz push a `main`.
4. Descarga el artefacto `DIVINE-GOLD-debug-apk`.

## Compilar desde Termux
Instala Git y OpenJDK 17. Después, desde la carpeta del proyecto:

```bash
gradle assembleDebug
```

Si no tienes Android SDK configurado en Termux, usa GitHub Actions para compilar en la nube.

## Recursos
Los iconos están en `app/src/main/res/drawable-nodpi/`. Para añadir uno nuevo, agrega un PNG cuadrado, por ejemplo `ic_whatsapp.png`, y su correspondiente `<item ... drawable="ic_whatsapp" />` en `appfilter.xml`.
