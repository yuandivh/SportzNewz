package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class articleBasketball : AppCompatActivity() {
    private lateinit var _rvBasketballArticle: RecyclerView
    var listNewsBasketball: ArrayList<News> = arrayListOf()
    val db = Firebase.firestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_article_basketball)

        _rvBasketballArticle = findViewById(R.id.rvBasketballArticle)

        showData()
    }

    fun addDataToList() {
        db.collection("tbNews").whereEqualTo("kategori", "Basketball")
            .get()
            .addOnSuccessListener { result ->
                listNewsBasketball.clear()
                for (document in result) {
                    val hasil = News(
                        document.data.get("idBerita").toString(),
                        document.data.get("judul").toString(),
                        document.data.get("isiBerita").toString(),
                        document.data.get("kategori").toString()
                    )
                    listNewsBasketball.add(hasil)
                }
                _rvBasketballArticle.adapter?.notifyDataSetChanged()
            }
    }

    fun showData() {
        _rvBasketballArticle.layoutManager = LinearLayoutManager(this)
        val adapterN = adapterNews(listNewsBasketball)
        _rvBasketballArticle.adapter = adapterN

        adapterN.setOnItemClickCallback(object : adapterNews.OnItemClickCallback {
            override fun onItemClicked(data: News) {
                val intent = Intent(this@articleBasketball, detailNews::class.java)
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