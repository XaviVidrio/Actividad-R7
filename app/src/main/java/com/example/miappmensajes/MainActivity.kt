package com.example.miappmensajes

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rootLayout = findViewById<View>(R.id.rootLayout)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        // 1. Botón Toast
        findViewById<Button>(R.id.btnToast).setOnClickListener {
            Toast.makeText(this, "¡Hola, Manuel! Esto es un Toast", Toast.LENGTH_SHORT).show()
        }

        // 2. Botón SnackBar con Acción
        findViewById<Button>(R.id.btnSnackBar).setOnClickListener {
            val snack = Snackbar.make(rootLayout, "Archivo eliminado", Snackbar.LENGTH_LONG)
            snack.setAction("Deshacer") {
                Toast.makeText(this, "Acción revertida", Toast.LENGTH_SHORT).show()
            }
            snack.show()
        }

        // 3. Botón AlertDialog
        findViewById<Button>(R.id.btnDialog).setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Confirmación")
            builder.setMessage("¿Estás seguro de que quieres continuar?")

            builder.setPositiveButton("Aceptar") { dialog, _ ->
                Toast.makeText(this, "Aceptaste", Toast.LENGTH_SHORT).show()
            }

            builder.setNegativeButton("Cancelar") { dialog, _ ->
                dialog.dismiss() // Cierra el diálogo
            }

            builder.create().show()
        }

        // 4. Botón ProgressBar (Simulación de 3 segundos)
        findViewById<Button>(R.id.btnProgress).setOnClickListener {
            progressBar.visibility = View.VISIBLE // Lo mostramos
            it.isEnabled = false // Deshabilitamos el botón para no repetir el clic

            Handler(Looper.getMainLooper()).postDelayed({
                progressBar.visibility = View.GONE // Lo ocultamos después de 3 seg
                it.isEnabled = true
                Toast.makeText(this, "Carga finalizada", Toast.LENGTH_SHORT).show()
            }, 3000)
        }
    }
}