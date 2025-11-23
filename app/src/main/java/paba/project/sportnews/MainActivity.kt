package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import paba.project.sportnews.apiNews.DcResponseNews
import paba.project.sportnews.apiNews.apiNewsService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mFragmentManager = supportFragmentManager
        val mfhome = fHome()

        mFragmentManager.findFragmentByTag(fHome::class.java.simpleName)
        mFragmentManager
            .beginTransaction()
            .add(R.id.frameContainer, mfhome, fHome::class.java.simpleName)
            .commit()

        val _profileBtn:ImageView = findViewById(R.id.btnProfile)
        val _homeBtn: ImageView = findViewById(R.id.btnHome)
        val _matchBtn: ImageView = findViewById(R.id.btnMatch)
        val _tvAPINews:TextView = findViewById(R.id.tvAPINews)

        _tvAPINews.setOnClickListener {
            startActivity(Intent(this@MainActivity,newsAPI::class.java))
        }

        _homeBtn.setOnClickListener {
            _homeBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.home_black))
            _profileBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.user_white))
            _matchBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.trophy))
            val mfHome = fHome()
            mFragmentManager.beginTransaction().apply {
                replace(R.id.frameContainer, mfHome, fHome::class.java.simpleName)
                addToBackStack(null)
                commit()
            }
        }
        _profileBtn.setOnClickListener {
            _profileBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.user_black))
            _homeBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.home_white))
            _matchBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.trophy))
            val mfProfile = fProfile()
            mFragmentManager.beginTransaction().apply {
                replace(R.id.frameContainer,mfProfile,fProfile::class.java.simpleName)
                addToBackStack(null)
                commit()
            }

        }

        _matchBtn.setOnClickListener {
            _homeBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.home_white))
            _profileBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.user_white))
            _matchBtn.setImageDrawable(ContextCompat.getDrawable(applicationContext,R.drawable.trophy_black))
            val mfPertandingan = fPertandingan()
            mFragmentManager.beginTransaction().apply {
                replace(R.id.frameContainer, mfPertandingan, fPertandingan::class.java.simpleName)
                addToBackStack(null)
                commit()

            }
        }

    }

}