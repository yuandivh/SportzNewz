package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class editNews : AppCompatActivity() {
    val db = Firebase.firestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_news)

        var dataIntent = intent.getParcelableExtra<News>("kirimDataBerita")
        var _etJudulEdit:EditText = findViewById(R.id.etJudulEdit)
        var _etIsiBeritaEdit:EditText = findViewById(R.id.etIsiBeritaEdit)
        var _btnSaveEdit:Button = findViewById(R.id.btnSaveEdit)
        var _radioGroupEdit:RadioGroup = findViewById(R.id.radioGroupEdit)
        var _rbBasketball:RadioButton = findViewById(R.id.rbBasketballEdit)
        var _rbSoccer:RadioButton = findViewById(R.id.rbSoccerEdit)
        var _rbTennis:RadioButton = findViewById(R.id.rbTennisEdit)
        var _rbBadminton:RadioButton = findViewById(R.id.rbBadmintonEdit)

        _etJudulEdit.setText(dataIntent!!.judul)
        _etIsiBeritaEdit.setText(dataIntent!!.isiBerita)
        var dataKategori = dataIntent.kategori

        if (_rbBasketball.text.toString() == dataKategori){
            _rbBasketball.isChecked = true
        }
        else if(_rbBadminton.text.toString() == dataKategori){
            _rbBadminton.isChecked = true
        }
        else if(_rbSoccer.text.toString() == dataKategori){
            _rbSoccer.isChecked = true
        }
        else if (_rbTennis.text.toString() == dataKategori){
            _rbTennis.isChecked = true
        }

        _radioGroupEdit.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId == R.id.rbBasketballEdit) {
                dataKategori = _rbBasketball.text.toString()
            } else if (checkedId == R.id.rbSoccerEdit) {
                dataKategori = _rbSoccer.text.toString()
            } else if (checkedId == R.id.rbTennisEdit) {
                dataKategori = _rbTennis.text.toString()
            } else if (checkedId == R.id.rbBadmintonEdit) {
                dataKategori = _rbBadminton.text.toString()
            }
        }
        _btnSaveEdit.setOnClickListener {
            var newData = News(dataIntent.idBerita.toString(),_etJudulEdit.text.toString(),_etIsiBeritaEdit.text.toString(),dataKategori.toString())
            db.collection("tbNews")
                .document(dataIntent.idBerita.toString())
                .set(newData)
                .addOnSuccessListener {
                    Toast.makeText(this,"Data berhasil di update",Toast.LENGTH_LONG).show()

                }
            finish()
//            startActivity(Intent(this,MainActivity::class.java))
        }
    }
}