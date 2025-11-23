package paba.project.sportnews

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class editProfile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var auth:FirebaseAuth
        val db = Firebase.firestore
        lateinit var userID:String
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)
        auth = Firebase.auth
        var intentData = intent.getParcelableExtra<Users>("kirimDataProfile")
        var _etFullname:EditText = findViewById(R.id.etFullNameProfile_Edit)
        var _btnSave:Button = findViewById(R.id.btnSaveEditProfile)
        _etFullname.setText(intentData!!.fullname.toString())
        userID = auth.currentUser!!.uid

        _btnSave.setOnClickListener {
            val docRef = db.collection("users").document(userID)
            val newData = Users(docRef.id,_etFullname.text.toString(),intentData.email.toString(),intentData.password.toString(),intentData.status.toString())

            docRef.set(newData).addOnSuccessListener {
                Toast.makeText(this@editProfile,"Edit Profile Success",Toast.LENGTH_LONG).show()
            }
            finish()
        }


    }
}