package com.example.viewbindingproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.viewbindingproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    /*
    private lateinit var edtValueNim: EditText
    private lateinit var edtValueNama: EditText
    private lateinit var btnValueSimpan: Button
    private lateinit var txtValueNim: TextView
    private lateinit var txtValueNama: TextView
    */
    private lateinit var binding: ActivityMainBinding

    var nim: String = ""
    var nama: String = ""
    var mahasiswa : Mahasiswa = Mahasiswa()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //binding = ActivityMainBinding.inflate(layoutInflater)
        //setContentView(binding.root)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        binding.btnSimpan.setOnClickListener {

            mahasiswa.nim = "NIM Anda : "+binding.editNim.text.toString()
            mahasiswa.nama = "Nama Anda : "+binding.editNama.text.toString()
            binding.mahasiswa = mahasiswa
            /*
            binding.txtNim.text = "NIM : " + nim
            binding.txtNama.text = "Nama Anda : " + nama
            */
            Toast.makeText(this, "Data Berhasil Disimpan", Toast.LENGTH_SHORT).show()
        }
        enableEdgeToEdge()
        /*
        setContentView(R.layout.activity_main)
        edtValueNim = findViewById(R.id.edit_nim)
        edtValueNama = findViewById(R.id.edit_nama)
        btnValueSimpan = findViewById(R.id.btn_simpan)
        txtValueNim = findViewById(R.id.txt_nim)
        txtValueNama = findViewById(R.id.txt_nama)

        btnValueSimpan.setOnClickListener{
            nim = edtValueNim.text.toString()
            nama = edtValueNama.text.toString()
            txtValueNama.text = "Nama : "+ nama
            txtValueNim.text = "NIM = " +nim
            Toast.makeText(this,"Data Berhasil Disimpan",Toast.LENGTH_SHORT).show()
        */
    }
}
