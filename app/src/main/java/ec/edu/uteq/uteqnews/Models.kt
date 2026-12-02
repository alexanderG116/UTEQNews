package ec.edu.uteq.uteqnews

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Long,
    val categoria: String = "",
    val titulo: String = "",
    @SerialName("imagen_url") val imagenUrl: String = "",
    val fecha: String = "",
    val enlace: String = ""
)

@Serializable
data class VideoYt(
    val id: Long,
    val titulo: String = "",
    @SerialName("imagen_url") val imagenUrl: String = "",
    val fecha: String = "",
    val enlace: String = ""
)

@Serializable
data class Revista(
    val id: Long,
    val titulo: String = "",
    val anio: Int = 0,
    val mes: Int = 0,
    @SerialName("imagen_url") val imagenUrl: String = "",
    val enlace: String = ""
)
