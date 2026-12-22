package com.divinegold.iconpack

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 15, 29)
        window.navigationBarColor = Color.rgb(8, 15, 29)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(Color.rgb(8, 15, 29))
        }
        fun label(text: String, size: Float, color: Int, bold: Boolean = false): TextView = TextView(this).apply {
            this.text = text; textSize = size; setTextColor(color); gravity = Gravity.CENTER
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(8, 12, 8, 12)
        }
        root.addView(label("✦  DIVINE GOLD  ✦", 30f, Color.rgb(238, 190, 82), true))
        root.addView(label("IMPERIAL ICON COLLECTION", 12f, Color.LTGRAY, true))
        root.addView(label("Oro celestial • Mármol blanco • Azul imperial", 14f, Color.WHITE))
        root.addView(label("VERSIÓN INICIAL 0.1.0", 11f, Color.rgb(238, 190, 82), true))
        root.addView(label("Incluye 16 iconos de muestra.\nEl catálogo se ampliará progresivamente a más de 200 aplicaciones.", 15f, Color.WHITE))
        root.addView(label("Para aplicar: abre la configuración de tu launcher y busca\nTemas / Iconos / Seleccionar paquete de iconos.\n\nHyperOS original puede requerir un tema MIUI/HyperOS;\nno todos los launchers aceptan paquetes externos.", 13f, Color.LTGRAY))
        root.addView(label("Diseñado para launchers compatibles con icon packs", 12f, Color.rgb(238, 190, 82)))
        setContentView(root)
    }
}
