package com.example.kt02_2142

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var  edtMaQuay: EditText
    private lateinit var  edtTenVatTu: EditText
    private lateinit var  edtTonDau: EditText
    private lateinit var  btnThem: Button
    private lateinit var  rvVatTu: RecylerView
    private lateinit var  txtDangChon: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenVatTu = findViewById(R.id.edtTenVatTu)
        btnThem = findViewById(R.id.btnThem)
        rvVatTu =  findViewById(R.id.rvVatTu)
        txtDangChon = findViewById(R.id.txtDangChon)

        }
    }
}