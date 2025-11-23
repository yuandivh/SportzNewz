package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class articleBadminton : AppCompatActivity() {
    private lateinit var _rvBadmintonArticle: RecyclerView
    var listNewsBadminton: ArrayList<News> = arrayListOf()
    val db = Firebase.firestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_article_badminton)

        _rvBadmintonArticle = findViewById(R.id.rvBadmintonArticle)

        showData()

    }
    fun addDataToList() {
        db.collection("tbNews").whereEqualTo("kategori", "Badminton")
            .get()
            .addOnSuccessListener { result ->
                listNewsBadminton.clear()
                for (document in result) {
                    val hasil = News(
                        document.data.get("idBerita").toString(),
                        document.data.get("judul").toString(),
                        document.data.get("isiBerita").toString(),
                        document.data.get("kategori").toString()
                    )
                    listNewsBadminton.add(hasil)
                }
                _rvBadmintonArticle.adapter?.notifyDataSetChanged()
            }
    }
    fun showData() {
        _rvBadmintonArticle.layoutManager = LinearLayoutManager(this)
        val adapterN = adapterNews(listNewsBadminton)
        _rvBadmintonArticle.adapter = adapterN

        adapterN.setOnItemClickCallback(object : adapterNews.OnItemClickCallback {
            override fun onItemClicked(data: News) {
                val intent = Intent(this@articleBadminton, detailNews::class.java)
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