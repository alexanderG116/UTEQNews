package ec.edu.uteq.uteqnews

import android.os.Bundle
import android.webkit.WebView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class VideosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val lista = findViewById<ListView>(R.id.lista)
        // Encabezado (logo) y pie ("UTEQ 2025") dentro del ListView, como en el diseño de referencia
        lista.addHeaderView(layoutInflater.inflate(R.layout.header_logos, lista, false), null, false)
        lista.addFooterView(layoutInflater.inflate(R.layout.footer_uteq, lista, false), null, false)

        lifecycleScope.launch {
            try {
                lista.adapter = VideoAdapter(Repo.videos())
            } catch (e: Exception) {
                Toast.makeText(this@VideosActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    // Al salir de la pantalla se pausan los reproductores para que el audio no siga sonando
    override fun onPause() {
        super.onPause()
        recorrerReproductores { it.onPause() }
    }

    override fun onResume() {
        super.onResume()
        recorrerReproductores { it.onResume() }
    }

    private fun recorrerReproductores(accion: (WebView) -> Unit) {
        val lista = findViewById<ListView>(R.id.lista)
        for (i in 0 until lista.childCount) {
            lista.getChildAt(i).findViewById<WebView>(R.id.webVideo)?.let(accion)
        }
    }
}
