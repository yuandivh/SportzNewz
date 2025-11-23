package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class articleSoccer : AppCompatActivity() {
    private lateinit var _rvSoccerArticle: RecyclerView
    var listNewsSoccer: ArrayList<News> = arrayListOf()
    val db = Firebase.firestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_article_soccer)

        _rvSoccerArticle = findViewById(R.id.rvSoccerArticle)
        showData()
    }


    fun addDataToList() {
        db.collection("tbNews").whereEqualTo("kategori", "Soccer")
            .get()
            .addOnSuccessListener { result ->
                listNewsSoccer.clear()
                for (document in result) {
                    val hasil = News(
                        document.data.get("idBerita").toString(),
                        document.data.get("judul").toString(),
                        document.data.get("isiBerita").toString(),
                        document.data.get("kategori").toString()
                    )
                    listNewsSoccer.add(hasil)
                }
                _rvSoccerArticle.adapter?.notifyDataSetChanged()
            }
    }

    fun showData() {
        _rvSoccerArticle.layoutManager = LinearLayoutManager(this)
        val adapterN = adapterNews(listNewsSoccer)
        _rvSoccerArticle.adapter = adapterN

        adapterN.setOnItemClickCallback(object : adapterNews.OnItemClickCallback {
            override fun onItemClicked(data: News) {
                val intent = Intent(this@articleSoccer, detailNews::class.java)
                intent.putExtra("kirimIsiBerita", data)
                startActivity(intent)
            }
        })
    }

    override fun onStart() {
        super.onStart()
        addDataToList()
    }
}