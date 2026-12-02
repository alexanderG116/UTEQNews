package ec.edu.uteq.uteqnews

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class NoticiasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val lista = findViewById<ListView>(R.id.lista)
        // Encabezado (logo) y pie ("UTEQ 2025") dentro del ListView, como en el diseño de referencia
        lista.addHeaderView(layoutInflater.inflate(R.layout.header_noticias, lista, false), null, false)
        lista.addFooterView(layoutInflater.inflate(R.layout.footer_uteq, lista, false), null, false)

        lifecycleScope.launch {
            try {
                lista.adapter = NoticiaAdapter(Repo.noticias())
            } catch (e: Exception) {
                Toast.makeText(this@NoticiasActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
