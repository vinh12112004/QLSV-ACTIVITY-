package com.example.myapplication

import java.io.Serializable

data class Student(
    var mssv: String,
    var hoTen: String,
    var sdt: String,
    var diaChi: String
) : Serializable {
    // Override toString để hiển thị tên và MSSV trên ListView đơn giản
    override fun toString(): String {
        return "$mssv - $hoTen"
    }
}