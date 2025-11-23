package paba.project.sportnews

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class addNews : AppCompatActivity() {
    val db = Firebase.firestore
    var kategori: String = ""
    lateinit var _etJudul: EditText
    lateinit var _etIsiBerita: EditText
    lateinit var _rbBasketball: RadioButton
    lateinit var _rbSoccer: RadioButton
    lateinit var _rbTennis: RadioButton
    lateinit var _rbBadminton: RadioButton
    lateinit var _radioGroup: RadioGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_news)


        _etJudul = findViewById(R.id.etJudul)
        _etIsiBerita = findViewById(R.id.etIsiBerita)
        _rbBasketball = findViewById(R.id.rbBasketball)
        _rbSoccer = findViewById(R.id.rbSoccer)
        _rbTennis = findViewById(R.id.rbTennis)
        _rbBadminton = findViewById(R.id.rbBadminton)
        _radioGroup = findViewById(R.id.radioGroup)
        var _btnAddNews: Button = findViewById(R.id.btnAddNews)


        _radioGroup.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId == R.id.rbBasketball) {
                kategori = _rbBasketball.text.toString()
            } else if (checkedId == R.id.rbSoccer) {
                kategori = _rbSoccer.text.toString()
            } else if (checkedId == R.id.rbTennis) {
                kategori = _rbTennis.text.toString()
            } else if (checkedId == R.id.rbBadminton) {
                kategori = _rbBadminton.text.toString()
            }
        }
        _btnAddNews.setOnClickListener {
            addData(
                _etJudul.text.toString(),
                _etIsiBerita.text.toString(),
                kategori
            )
            kategori = ""
            finish()
        }
    }

    fun addData(judul: String, isiBerita: String, kategori: String) {
        val docRef = db.collection("tbNews").document()
        val newData = News(docRef.id, judul, isiBerita, kategori)
        docRef.set(newData)
            .addOnSuccessListener {
                _etJudul.setText("")
                _etIsiBerita.setText("")
                Toast.makeText(this, "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Log.e(
                    "PROJ_ONFIREBASE",
                    "Error adding document",
                    e
                )
            }
    }
}