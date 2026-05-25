package com.example.accesolabredes2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class AdminActivity : AppCompatActivity() {
    lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        db = DBHelper(this)

        val txtId = findViewById<EditText>(R.id.txtIdAdmin)
        val txtNControl = findViewById<EditText>(R.id.txtNControlAdmin)
        val txtNombre = findViewById<EditText>(R.id.txtNombreAdmin)
        val txtGrupo = findViewById<EditText>(R.id.txtGrupoAdmin)
        val txtCarrera = findViewById<EditText>(R.id.txtCarreraAdmin)
        val txtDocente = findViewById<EditText>(R.id.txtDocenteAdmin)
        val txtMateria = findViewById<EditText>(R.id.txtMateriaAdmin)
        val txtActividad = findViewById<EditText>(R.id.txtActividadAdmin)
        val txtFecha = findViewById<EditText>(R.id.txtFechaAdmin)
        val txtHoraEntrada = findViewById<EditText>(R.id.txtHoraEntradaAdmin)
        val txtHoraSalida = findViewById<EditText>(R.id.txtHoraSalidaAdmin)

        val btnConsultar = findViewById<Button>(R.id.btnConsultarAdmin)
        val btnModificar = findViewById<Button>(R.id.btnModificarAdmin)
        val btnEliminar = findViewById<Button>(R.id.btnEliminarAdmin)
        val txtResultado = findViewById<TextView>(R.id.txtResultadoAdmin)

        // READ
        btnConsultar.setOnClickListener {
            val cursor = db.consultar()
            var datos = ""
            while(cursor.moveToNext()){
                datos += "ID: ${cursor.getInt(0)} | Control: ${cursor.getString(1)}\n" +
                        "Alumno: ${cursor.getString(2)} | Grupo: ${cursor.getString(3)}\n" +
                        "Carrera: ${cursor.getString(4)}\n" +
                        "Materia: ${cursor.getString(6)} | Actividad: ${cursor.getString(7)}\n" +
                        "Fecha: ${cursor.getString(8)} | Entrada: ${cursor.getString(9)} | Salida: ${cursor.getString(10)}\n" +
                        "--------------------------------------------------\n\n"
            }
            txtResultado.text = if (datos.isEmpty()) "Sin registros." else datos
        }

        // UPDATE
        btnModificar.setOnClickListener {
            val idStr = txtId.text.toString()
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Escribe un ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val res = db.actualizar(
                idStr, txtNControl.text.toString(), txtNombre.text.toString(), txtGrupo.text.toString(),
                txtCarrera.text.toString(), txtDocente.text.toString(), txtMateria.text.toString(),
                txtActividad.text.toString(), txtFecha.text.toString(), txtHoraEntrada.text.toString(),
                txtHoraSalida.text.toString()
            )
            if (res) {
                Toast.makeText(this, "Modificado correctamente", Toast.LENGTH_SHORT).show()
                limpiarTodo(txtId, txtNControl, txtNombre, txtGrupo, txtCarrera, txtDocente, txtMateria, txtActividad, txtFecha, txtHoraEntrada, txtHoraSalida)
            }
        }

        // DELETE
        btnEliminar.setOnClickListener {
            val idStr = txtId.text.toString()
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Escribe un ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (db.eliminar(idStr)) {
                Toast.makeText(this, "Eliminado con éxito", Toast.LENGTH_SHORT).show()
                limpiarTodo(txtId, txtNControl, txtNombre, txtGrupo, txtCarrera, txtDocente, txtMateria, txtActividad, txtFecha, txtHoraEntrada, txtHoraSalida)
                txtResultado.text = ""
            }
        }
    }

    private fun limpiarTodo(vararg campos: EditText) {
        for (campo in campos) campo.setText("")
    }
}