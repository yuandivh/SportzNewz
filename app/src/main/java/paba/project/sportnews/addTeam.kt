package paba.project.sportnews

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class addTeam : AppCompatActivity() {
    val db = Firebase.firestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_team)

        var _etAddTeam:EditText = findViewById(R.id.etInputTeam)
        var _btnAddTeam:Button = findViewById(R.id.btnAddTeam)
        var _btnBackPage:Button = findViewById(R.id.btnBackOnAddTeam)

        _btnAddTeam.setOnClickListener {
            if (_etAddTeam.text.isNullOrEmpty()){
                _etAddTeam.setError("Harus diisi!!!")
            }
            else {
                var docRef = db.collection("tbNamaTeam").document()
                val newData = Team(docRef.id, _etAddTeam.text.toString())
                docRef.set(newData)
                    .addOnSuccessListener {
                        _etAddTeam.setText("")
                        Toast.makeText(this@addTeam, "Add Team Success", Toast.LENGTH_LONG).show()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this@addTeam, "Add Team FAILED!!!", Toast.LENGTH_LONG).show()
                    }
            }
        }
        _btnBackPage.setOnClickListener {
            finish()
        }

    }
}