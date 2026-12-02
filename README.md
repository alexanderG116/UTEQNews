# UTEQ News (Android, Kotlin)

App móvil que muestra noticias, videos de resúmenes semanales y revistas mensuales de la UTEQ.
Usa ListView con adaptadores personalizados, Glide y el SDK de Supabase.

## Cómo abrirla
1. Android Studio -> File -> Open -> carpeta `UTEQNews`.
2. Esperar el Gradle Sync.
3. Ejecutar en un emulador o celular con internet.

## Supabase
La URL y la clave pública están en `SupabaseProvider.kt`.
Tablas: `noticias`, `videos_youtube`, `revistas`.

## Capturas de pantalla

### Inicio
![Inicio](capturas/inicio.png)

### Noticias UTEQ
![Noticias](capturas/noticias.png)

### Videos de resúmenes semanales
![Videos](capturas/videos.png)

### Revistas mensuales
![Revistas](capturas/revistas.png)