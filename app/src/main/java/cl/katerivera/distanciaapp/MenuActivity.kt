package cl.katerivera.distanciaapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity

class MenuActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val texto = TextView(this)
        texto.text = "Bienvenido al menú"
        texto.textSize = 24f

        setContentView(texto)
    }
}