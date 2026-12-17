
package com.sensiffpro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(15, 15, 15)
        window.navigationBarColor = Color.BLACK

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.rgb(18, 18, 18))

        val titulo = TextView(this)
        titulo.text = "SENSIFFPRO 🔥"
        titulo.textSize = 30f
        titulo.setTextColor(Color.RED)
        titulo.gravity = Gravity.CENTER

        val subtitulo = TextView(this)
        subtitulo.text = "GERADOR DE SENSIBILIDADE"
        subtitulo.textSize = 17f
        subtitulo.setTextColor(Color.WHITE)
        subtitulo.gravity = Gravity.CENTER

        val botao = Button(this)
        botao.text = "GERAR SENSIBILIDADE"

        val resultado = TextView(this)
        resultado.textSize = 18f
        resultado.setTextColor(Color.WHITE)
        resultado.gravity = Gravity.CENTER

        botao.setOnClickListener {
            resultado.text = """
                SENSIBILIDADE GERADA

                Geral: 95
                Ponto vermelho: 90
                Mira 2x: 85
                Mira 4x: 80
                AWM: 50
                Olhadinha: 75

                Ajuste conforme seu aparelho!
            """.trimIndent()
        }

        layout.addView(titulo)
        layout.addView(subtitulo)
        layout.addView(botao)
        layout.addView(resultado)

        setContentView(layout)
    }
}
