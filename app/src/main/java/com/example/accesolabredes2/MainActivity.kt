package com.example.accesolabredes2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DBHelper(this)

        val txtNControl = findViewById<EditText>(R.id.txtNControl)
        val txtNombre = findViewById<EditText>(R.id.txtNombre)
        val txtGrupo = findViewById<EditText>(R.id.txtGrupo)
        val txtCarrera = findViewById<EditText>(R.id.txtCarrera)
        val txtDocente = findViewById<EditText>(R.id.txtDocente)
        val txtMateria = findViewById<EditText>(R.id.txtMateria)
        val txtActividad = findViewById<EditText>(R.id.txtActividad)
        val txtFecha = findViewById<EditText>(R.id.txtFecha)
        val txtHoraEntrada = findViewById<EditText>(R.id.txtHoraEntrada)
        val txtHoraSalida = findViewById<EditText>(R.id.txtHoraSalida)

        val btnAutoFecha = findViewById<Button>(R.id.btnAutoFecha)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnIrAdmin = findViewById<Button>(R.id.btnIrAdmin)

        btnAutoFecha.setOnClickListener {
            txtFecha.setText(SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date()))
            txtHoraEntrada.setText(SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date()))
            txtHoraSalida.setText("En laboratorio")
        }

        btnGuardar.setOnClickListener {
            if(txtNControl.text.isEmpty() || txtNombre.text.isEmpty()){
                Toast.makeText(this, "Completa el No. Control y Nombre", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val res = db.insertar(
                txtNControl.text.toString(), txtNombre.text.toString(), txtGrupo.text.toString(),
                txtCarrera.text.toString(), txtDocente.text.toString(), txtMateria.text.toString(),
                txtActividad.text.toString(), txtFecha.text.toString(), txtHoraEntrada.text.toString(),
                txtHoraSalida.text.toString()
            )
            if(res){
                Toast.makeText(this, "Acceso Guardado Correctamente", Toast.LENGTH_SHORT).show()
                limpiarCampos(txtNControl, txtNombre, txtGrupo, txtCarrera, txtDocente, txtMateria, txtActividad, txtFecha, txtHoraEntrada, txtHoraSalida)
            }
        }

        // ACCIÓN: Ventana emergente para validar credenciales de Python ('admin' y '1234')
        btnIrAdmin.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Acceso Administrador")

            // Contenedor dinámico para pedir datos
            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.VERTICAL
            layout.setPadding(50, 20, 50, 20)

            val inputUser = EditText(this)
            inputUser.hint = "Usuario"
            layout.addView(inputUser)

            val inputPass = EditText(this)
            inputPass.hint = "Contraseña"
            inputPass.inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
            layout.addView(inputPass)

            builder.setView(layout)

            builder.setPositiveButton("Entrar") { _, _ ->
                val usuario = inputUser.text.toString()
                val contrasena = inputPass.text.toString()

                // Validación exacta de tu script
                if (usuario == "admin" && contrasena == "1234") {
                    val intent = Intent(this, AdminActivity::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }
            builder.setNegativeButton("Cancelar") { dialog, _ -> dialog.cancel() }
            builder.show()
        }
    }

    private fun limpiarCampos(vararg campos: EditText) {
        for (campo in campos) campo.setText("")
    }
}