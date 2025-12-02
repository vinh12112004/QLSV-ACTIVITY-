package com.example.myapplication

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val edtMssv = findViewById<EditText>(R.id.edtMssvDetail)
        val edtName = findViewById<EditText>(R.id.edtNameDetail)
        val edtPhone = findViewById<EditText>(R.id.edtPhoneDetail)
        val edtAddress = findViewById<EditText>(R.id.edtAddressDetail)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)

        // Nhận dữ liệu từ Main gửi sang
        val student = intent.getSerializableExtra("STUDENT_DATA") as? Student

        // Hiển thị dữ liệu lên EditText
        if (student != null) {
            edtMssv.setText(student.mssv)
            edtName.setText(student.hoTen)
            edtPhone.setText(student.sdt)
            edtAddress.setText(student.diaChi)
        }

        btnUpdate.setOnClickListener {
            // Lấy dữ liệu mới sau khi người dùng sửa
            val newMssv = edtMssv.text.toString()
            val newName = edtName.text.toString()
            val newPhone = edtPhone.text.toString()
            val newAddress = edtAddress.text.toString()

            val updatedStudent = Student(newMssv, newName, newPhone, newAddress)

            val resultIntent = Intent()
            resultIntent.putExtra("UPDATED_STUDENT", updatedStudent)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}