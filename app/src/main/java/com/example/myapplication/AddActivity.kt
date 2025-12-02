package com.example.myapplication

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        val edtMssv = findViewById<EditText>(R.id.edtMssv)
        val edtName = findViewById<EditText>(R.id.edtName)
        val edtPhone = findViewById<EditText>(R.id.edtPhone)
        val edtAddress = findViewById<EditText>(R.id.edtAddress)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val mssv = edtMssv.text.toString()
            val name = edtName.text.toString()
            val phone = edtPhone.text.toString()
            val address = edtAddress.text.toString()

            if (mssv.isNotEmpty() && name.isNotEmpty()) {
                val newStudent = Student(mssv, name, phone, address)

                val intent = Intent()
                intent.putExtra("NEW_STUDENT", newStudent)
                setResult(Activity.RESULT_OK, intent)
                finish() // Đóng activity quay về Main
            }
        }
    }
}