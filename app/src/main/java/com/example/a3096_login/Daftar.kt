package com.example.a3096_login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Daftar : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.daftar)


val t_daftar: TextView = findViewById(R.id.tv_daftar)
val t_kelamin: RadioGroup = findViewById(R.id.jeniskelamin)
val t_pria: RadioButton = findViewById(R.id.pria)
val t_wanita: RadioButton = findViewById(R.id.wanita)
val t_setujudgnsyaratketentuan: CheckBox = findViewById(R.id.setujudgnsyaratketentuan)

        t_daftar.text = "selamat datang! mau bikin akun?"

        t_kelamin.setOnClickListener {}
        t_pria.setOnClickListener {}
        t_wanita.setOnClickListener {}
        t_setujudgnsyaratketentuan.setOnClickListener {}

    }
}