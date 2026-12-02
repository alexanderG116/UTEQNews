package ec.edu.uteq.uteqnews

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.net.Uri
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import com.bumptech.glide.Glide

/** Rellena las vistas de cada fila de los ListView. */
object Binder {

    /** Abre un enlace con un Intent (navegador, app de YouTube, visor de PDF...). */
    fun abrir(ctx: Context, url: String) {
        try {
            ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(ctx, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }

    /** La fecha llega como yyyy-MM-dd (o con hora); se muestra yyyy-MM-dd. */
    private fun fecha(iso: String) = iso.take(10)

    private fun colorCategoria(cat: String): Int = when (cat.trim().lowercase()) {
        "institucional" -> Color.parseColor("#4E8B3A")
        "académica", "academica" -> Color.parseColor("#C9C900")
        "investigación", "investigacion" -> Color.parseColor("#1E88E5")
        "vinculación", "vinculacion" -> Color.parseColor("#E65100")
        "movilidad estudiantil" -> Color.parseColor("#E09A5B")
        else -> Color.parseColor("#0B7A1A")
    }

    private fun subrayar(tv: TextView, texto: String) {
        tv.text = texto
        tv.paintFlags = tv.paintFlags or Paint.UNDERLINE_TEXT_FLAG
    }

    fun noticia(v: View, n: Noticia) {
        val tvCat = v.findViewById<TextView>(R.id.tvCategoria)
        tvCat.text = n.categoria
        tvCat.setTextColor(colorCategoria(n.categoria))
        v.findViewById<TextView>(R.id.tvTitular).text = n.titulo
        v.findViewById<TextView>(R.id.tvFechaNoticia).text = "Publicada el: ${fecha(n.fecha)}"
        val img = v.findViewById<ImageView>(R.id.imgNoticia)
        Glide.with(v.context).load(n.imagenUrl).into(img)
        val enlace = v.findViewById<TextView>(R.id.tvEnlaceNoticia)
        subrayar(enlace, n.enlace)
        val click = View.OnClickListener { abrir(v.context, n.enlace) }
        enlace.setOnClickListener(click)
        img.setOnClickListener(click)
    }

    /** Extrae el id de 11 caracteres de un enlace de YouTube (watch, shorts, youtu.be, embed). */
    private fun youtubeId(url: String): String? =
        Regex("(?:shorts/|v=|youtu\\.be/|embed/)([A-Za-z0-9_-]{11})").find(url)?.groupValues?.get(1)

    @SuppressLint("SetJavaScriptEnabled")
    fun video(v: View, vd: VideoYt) {
        v.findViewById<TextView>(R.id.tvTituloVideo).text = vd.titulo
        v.findViewById<TextView>(R.id.tvFechaVideo).text = "Publicado el: ${fecha(vd.fecha)}"

        val img = v.findViewById<ImageView>(R.id.imgVideo)
        val play = v.findViewById<ImageView>(R.id.imgPlay)
        val web = v.findViewById<WebView>(R.id.webVideo)
        val id = youtubeId(vd.enlace)

        // Las filas se reutilizan: se restablece el estado (miniatura visible, reproductor detenido)
        web.stopLoading()
        web.loadUrl("about:blank")
        web.visibility = View.GONE
        img.visibility = View.VISIBLE
        play.visibility = View.VISIBLE

        // Si no hay portada en la tabla, se usa la miniatura que YouTube genera
        val portada = vd.imagenUrl.ifBlank {
            if (id != null) "https://img.youtube.com/vi/$id/hqdefault.jpg" else ""
        }
        Glide.with(v.context).load(portada).into(img)

        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.mediaPlaybackRequiresUserGesture = false
        web.webViewClient = object : WebViewClient() {
            // Si el usuario pulsa "Ver en YouTube" dentro del reproductor, se abre la app/navegador
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                if (!request.isForMainFrame) return false
                abrir(view.context, request.url.toString())
                return true
            }
        }
        web.webChromeClient = WebChromeClient()

        // Tocar la portada reproduce el video dentro de la misma fila
        val reproducir = View.OnClickListener {
            if (id == null) {
                abrir(v.context, vd.enlace)
            } else {
                img.visibility = View.GONE
                play.visibility = View.GONE
                web.visibility = View.VISIBLE
                val html = "<html><body style=\"margin:0;background:#000\">" +
                    "<iframe src=\"https://www.youtube.com/embed/$id?autoplay=1&playsinline=1&rel=0&origin=https://www.youtube.com\" " +
                    "referrerpolicy=\"strict-origin-when-cross-origin\" " +
                    "style=\"position:absolute;top:0;left:0;width:100%;height:100%;border:0\" " +
                    "allow=\"autoplay; encrypted-media; fullscreen\" allowfullscreen></iframe>" +
                    "</body></html>"
                web.loadDataWithBaseURL("https://www.youtube.com", html, "text/html", "utf-8", null)
            }
        }
        img.setOnClickListener(reproducir)
        play.setOnClickListener(reproducir)

        // El enlace de abajo abre YouTube (app o navegador)
        val enlace = v.findViewById<TextView>(R.id.tvEnlaceVideo)
        subrayar(enlace, vd.enlace)
        enlace.setOnClickListener { abrir(v.context, vd.enlace) }
    }

    fun revista(v: View, r: Revista) {
        v.findViewById<TextView>(R.id.tvTitulo).text = r.titulo
        v.findViewById<TextView>(R.id.tvFecha).text = "Año: ${r.anio} Mes ${r.mes}"
        val img = v.findViewById<ImageView>(R.id.imgPortada)
        Glide.with(v.context).load(r.imagenUrl).into(img)
        val enlace = v.findViewById<TextView>(R.id.tvEnlace)
        subrayar(enlace, r.enlace)
        val click = View.OnClickListener { abrir(v.context, r.enlace) }
        enlace.setOnClickListener(click)
        img.setOnClickListener(click)
    }
}
