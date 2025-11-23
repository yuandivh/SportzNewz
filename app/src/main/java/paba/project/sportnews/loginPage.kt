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
import com.google.rpc.RetryInfo
import paba.project.sportnews.apiNews.DcResponseNews
import paba.project.sportnews.apiNews.apiNewsService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class loginPage : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_page)

        var _tvSignup:TextView = findViewById(R.id.tvSignup)
        var _etEmail:EditText = findViewById(R.id.etEmail_Login)
        var _etPassword:EditText = findViewById(R.id.etPassword_Login)
        var _btnLogin:Button = findViewById(R.id.btnLogin)

        auth = Firebase.auth

        _tvSignup.setOnClickListener{
            startActivity(Intent(this@loginPage,signupPage::class.java))
        }

        _btnLogin.setOnClickListener {

            var email = _etEmail.text.toString()
            var password = _etPassword.text.toString()

            if (TextUtils.isEmpty(email)){
                _etEmail.setError("Email Required")
                return@setOnClickListener
            }
            if (TextUtils.isEmpty(password)){
                _etPassword.setError("Password Required")
                return@setOnClickListener
            }
            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener() { task ->
                    if (task.isSuccessful) {
                        startActivity(Intent(this@loginPage,MainActivity::class.java))
                        Toast.makeText(this,"Login Successful",Toast.LENGTH_LONG).show()
                        finish()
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