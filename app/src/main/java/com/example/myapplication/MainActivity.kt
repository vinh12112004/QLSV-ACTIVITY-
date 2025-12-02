package com.example.myapplication

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import java.util.ArrayList

class MainActivity : AppCompatActivity() {

    private lateinit var lvStudent: ListView
    private lateinit var adapter: ArrayAdapter<Student>
    private lateinit var studentList: ArrayList<Student>

    private var selectedPosition: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        lvStudent = findViewById(R.id.lvStudent)
        val btnAddStudent: Button = findViewById(R.id.btnAddStudent) // Ánh xạ nút THÊM

        studentList = ArrayList()

        studentList.add(Student("2020001", "Nguyễn Văn A", "090123456", "Hà Nội"))
        studentList.add(Student("2020002", "Trần Thị B", "090987654", "TP.HCM"))

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, studentList)
        lvStudent.adapter = adapter

        // --- Xử lý sự kiện Button THÊM SINH VIÊN ---
        btnAddStudent.setOnClickListener {
            val intent = Intent(this, AddActivity::class.java)
            addStudentLauncher.launch(intent)
        }

        // Sự kiện click vào item -> Mở DetailActivity
        lvStudent.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            selectedPosition = position
            val intent = Intent(this, DetailActivity::class.java)
            // Gửi object sinh viên sang DetailActivity
            intent.putExtra("STUDENT_DATA", studentList[position])
            updateStudentLauncher.launch(intent)
        }
    }

    // --- Xử lý kết quả trả về (Callback) ---

    // 1. Launcher cho việc THÊM sinh viên
    private val addStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            // Lấy object student mới
            val newStudent = data?.getSerializableExtra("NEW_STUDENT") as? Student
            if (newStudent != null) {
                studentList.add(newStudent)
                adapter.notifyDataSetChanged()
            }
        }
    }

    // 2. Launcher cho việc SỬA sinh viên
    private val updateStudentLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val updatedStudent = data?.getSerializableExtra("UPDATED_STUDENT") as? Student

            if (updatedStudent != null && selectedPosition != -1) {
                studentList[selectedPosition] = updatedStudent
                adapter.notifyDataSetChanged()
            }
        }
    }
}