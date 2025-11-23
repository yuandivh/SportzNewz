package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.TextUtils
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class signupPage : AppCompatActivity() {
    private lateinit var auth:FirebaseAuth
    var db = Firebase.firestore
    lateinit var userID:String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup_page)

        var _btnSignUp:Button = findViewById(R.id.btnSignUp)
        var _etEmail:EditText = findViewById(R.id.etEmail_Signup)
        var _etPassword:EditText = findViewById(R.id.etPassword_Signup)
        var _etFullName:EditText = findViewById(R.id.etFullName_Signup)
        var _tvLogin:TextView = findViewById(R.id.tvLogin)

        auth = Firebase.auth

        _tvLogin.setOnClickListener{
            startActivity(Intent(this@signupPage,loginPage::class.java))
        }
        _btnSignUp.setOnClickListener {
            var email = _etEmail.text.toString()
            var password = _etPassword.text.toString()
            if (TextUtils.isEmpty(email)){
                _etEmail.setError("Email required")
                return@setOnClickListener
            }
            if (TextUtils.isEmpty(password)){
                _etPassword.setError("Password required")
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener() { task ->
                    if (task.isSuccessful) {
                        // Sign in success, update UI with the signed-in user's information
                        userID = auth.currentUser!!.uid
                        val data = Users(userID,_etFullName.text.toString(),email,password,"user")
                        db.collection("users").document(userID).set(data)
                            .addOnSuccessListener {
                                _etFullName.setText("")
                                _etEmail.setText("")
                                _etPassword.setText("")
                                Toast.makeText(this,"Account Created",Toast.LENGTH_LONG).show()
                                finish()
                            }

                    } else {
                        // If sign in fails, display a message to the user.
                        Toast.makeText(
                            baseContext,
                            "Authentication failed.",
                            Toast.LENGTH_SHORT,
                        ).show()
                    }
                }
        }

    }
}