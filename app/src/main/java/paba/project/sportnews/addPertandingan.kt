package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase
import paba.project.sportnews.databinding.ActivityMainBinding

class addPertandingan : AppCompatActivity() {
    val db = Firebase.firestore

    var kategori: String = ""
    lateinit var _etScore1: EditText
    lateinit var _etScore2: EditText
    lateinit var _etTanggal: EditText
    lateinit var _rbBasket: RadioButton
    lateinit var _rbSepakBola: RadioButton
    lateinit var _rbTenis: RadioButton
    lateinit var _rbBulutangkis: RadioButton
    lateinit var _radioGroup2: RadioGroup
    lateinit var _tvAddNewTeam:TextView
    private lateinit var binding:ActivityMainBinding
    lateinit var _actvTeam1:AutoCompleteTextView
    lateinit var _actvTeam2:AutoCompleteTextView
    var items:ArrayList<String> = arrayListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_pertandingan)

        _etScore1 = findViewById(R.id.etScore1)
        _etScore2 = findViewById(R.id.etScore2)
        _etTanggal = findViewById(R.id.etTanggal)
        _rbBasket = findViewById(R.id.rbBasket)
        _rbSepakBola = findViewById(R.id.rbSepakBola)
        _rbTenis = findViewById(R.id.rbTenis)
        _rbBulutangkis = findViewById(R.id.rbBuluTangkis)
        _radioGroup2 = findViewById(R.id.radioGroup2)
        _tvAddNewTeam = findViewById(R.id.tvAddNewTeam)
        _actvTeam1 = findViewById(R.id.dropdown_fieldTeam1)
        _actvTeam2 = findViewById(R.id.dropdown_fieldTeam2)
        var _btnAddPertandingan: Button = findViewById(R.id.btnAddPertandingan)

        val adapter = ArrayAdapter(this,R.layout.list_item,items)
        _actvTeam1.setAdapter(adapter)
        _actvTeam2.setAdapter(adapter)


        _tvAddNewTeam.setOnClickListener {
            startActivity(Intent(this@addPertandingan,addTeam::class.java))
        }

        _radioGroup2.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId == R.id.rbBasket) {
                kategori = _rbBasket.text.toString()
            } else if (checkedId == R.id.rbSepakBola) {
                kategori = _rbSepakBola.text.toString()
            } else if (checkedId == R.id.rbTenis) {
                kategori = _rbTenis.text.toString()
            } else if (checkedId == R.id.rbBuluTangkis) {
                kategori = _rbBulutangkis.text.toString()
            }
        }
        _btnAddPertandingan.setOnClickListener {
            addData(
                kategori,
                _actvTeam1.text.toString(),
                _actvTeam2.text.toString(),
                _etScore1.text.toString(),
                _etScore2.text.toString(),
                _etTanggal.text.toString()
            )
            kategori = ""
            finish()
        }


    }
    fun addData(kategori: String, namateam1: String, namateam2: String, score1: String,score2: String,tanggal: String) {
        val docRef = db.collection("tbPertandingan").document()
        val newData =
            pertandingan(docRef.id, kategori, namateam1, namateam2, score1, score2, tanggal)
        docRef.set(newData)
            .addOnSuccessListener {
                _actvTeam1.setText("Choose Team 1")
                _actvTeam2.setText("Choose Team 2")
                _etScore1.setText("")
                _etScore2.setText("")
                _etTanggal.setText("")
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
    fun prepareTeamData(){
        db.collection("tbNamaTeam").get().addOnSuccessListener {result ->
            items.clear()
            for (document in result){
                items.add(document.data.get("namateam").toString())
            }
        }
    }

    override fun onStart() {
        super.onStart()
        prepareTeamData()
    }
}