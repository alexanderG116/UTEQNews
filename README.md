# UTEQ News (Android, Kotlin)

App con ListView + adaptadores personalizados, Glide y SDK de Supabase.

## Abrir
1. Android Studio -> File -> Open -> carpeta `UTEQNews`.
2. Esperar el Gradle Sync (acepta instalar el SDK 35 si lo pide).
3. Run en emulador o celular (necesita Internet).

## Pantallas
- Inicio: tres botones de acceso.
- `NoticiasActivity`: últimas 10 noticias (tabla `noticias`, orden `fecha` desc).
- `VideosActivity`: últimos 10 videos (tabla `videos_youtube`, orden `fecha` desc).
- `RevistasActivity`: últimas 10 revistas (tabla `revistas`, orden `anio` y `mes` desc).

## Supabase
URL y publishable key en `SupabaseProvider.kt`.
