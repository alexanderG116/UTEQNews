package ec.edu.uteq.uteqnews

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

/** Pantalla de inicio: acceso a las tres interfaces de la actividad. */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<View>(R.id.btnNoticias).setOnClickListener {
            startActivity(Intent(this, NoticiasActivity::class.java))
        }
        findViewById<View>(R.id.btnVideos).setOnClickListener {
            startActivity(Intent(this, VideosActivity::class.java))
        }
        findViewById<View>(R.id.btnRevistas).setOnClickListener {
            startActivity(Intent(this, RevistasActivity::class.java))
        }
    }
}
