package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class articleTennis : AppCompatActivity() {
    private lateinit var _rvTennisArticle: RecyclerView
    var listNewsTennis: ArrayList<News> = arrayListOf()
    val db = Firebase.firestore
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_article_tennis)

        _rvTennisArticle = findViewById(R.id.rvTennisArticle)

        showData()
    }

    fun addDataToList() {
        db.collection("tbNews").whereEqualTo("kategori", "Tennis")
            .get()
            .addOnSuccessListener { result ->
                listNewsTennis.clear()
                for (document in result) {
                    val hasil = News(
                        document.data.get("idBerita").toString(),
                        document.data.get("judul").toString(),
                        document.data.get("isiBerita").toString(),
                        document.data.get("kategori").toString()
                    )
                    listNewsTennis.add(hasil)
                }
                _rvTennisArticle.adapter?.notifyDataSetChanged()
            }
    }

    fun showData() {
        _rvTennisArticle.layoutManager = LinearLayoutManager(this)
        val adapterN = adapterNews(listNewsTennis)
        _rvTennisArticle.adapter = adapterN

        adapterN.setOnItemClickCallback(object : adapterNews.OnItemClickCallback {
            override fun onItemClicked(data: News) {
                val intent = Intent(this@articleTennis, detailNews::class.java)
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