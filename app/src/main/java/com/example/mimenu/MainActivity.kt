package com.example.mimenu

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode
import androidx.appcompat.widget.PopupMenu
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var txtMenu: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        txtMenu = findViewById(R.id.txtMenu)
        txtMenu.setOnClickListener { mostrarMenuEmergente() }
        txtMenu.setOnLongClickListener {
            mostrarMenuContextual()
            true
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun mostrarMenuEmergente() {
        PopupMenu(this, txtMenu).apply {
            menuInflater.inflate(R.menu.menu_emergente, menu)
            setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.id_saludar -> {
                        Toast.makeText(this@MainActivity, R.string.saludo_menu, Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.id_cambiar_texto -> {
                        txtMenu.setText(R.string.texto_cambiado)
                        true
                    }
                    else -> false
                }
            }
            show()
        }
    }

    private fun mostrarMenuContextual() {
        startSupportActionMode(object : ActionMode.Callback {
            override fun onCreateActionMode(modo: ActionMode, menu: Menu): Boolean {
                modo.menuInflater.inflate(R.menu.menu_contextual, menu)
                modo.title = getString(R.string.menu_contextual)
                return true
            }

            override fun onPrepareActionMode(modo: ActionMode, menu: Menu) = false

            override fun onActionItemClicked(modo: ActionMode, item: MenuItem): Boolean {
                when (item.itemId) {
                    R.id.id_copiar_texto -> {
                        val portapapeles = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        portapapeles.setPrimaryClip(ClipData.newPlainText(getString(R.string.vista_menu), txtMenu.text))
                        Toast.makeText(this@MainActivity, R.string.texto_copiado, Toast.LENGTH_SHORT).show()
                    }
                    R.id.id_restaurar_texto -> txtMenu.setText(R.string.vista_menu)
                    else -> return false
                }
                modo.finish()
                return true
            }

            override fun onDestroyActionMode(modo: ActionMode) = Unit
        })
    }
}
