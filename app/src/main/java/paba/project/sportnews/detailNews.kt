package paba.project.sportnews

import android.content.DialogInterface
import android.content.Intent
import android.media.Image
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import org.w3c.dom.Text

class detailNews : AppCompatActivity() {
    val db = Firebase.firestore

    var listDetailNews: ArrayList<News> = arrayListOf()
    lateinit var idberita: String
    lateinit var _rvDetailNews: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_news)

        var dataIntent = intent.getParcelableExtra<News>("kirimIsiBerita")
        idberita = dataIntent?.idBerita.toString()
        _rvDetailNews = findViewById(R.id.rvDetailNews)
        showData()
    }

    fun addDatatoList() {
        db.collection("tbNews").document(idberita)
            .get().addOnSuccessListener {
                listDetailNews.clear()
                listDetailNews.add(
                    News(
                        it.getString("idBerita"),
                        it.getString("judul"),
                        it.getString("isiBerita"),
                        it.getString("kategori")
                    )
                )
                _rvDetailNews.adapter?.notifyDataSetChanged()
            }

    }

    fun showData() {
        _rvDetailNews.layoutManager = LinearLayoutManager(this)
        val adapterDN = adapterDetailNews(listDetailNews)
        _rvDetailNews.adapter = adapterDN

        adapterDN.setOnItemClickCallback(object : adapterDetailNews.OnItemClickCallback {
            override fun onItemClicked(data: News) {
                var intent = Intent(this@detailNews, editNews::class.java)
                intent.putExtra("kirimDataBerita", data)
                startActivity(intent)
            }

            override fun deleteNews(data: News) {
                AlertDialog.Builder(this@detailNews).setTitle("Hapus Berita")
                    .setMessage("Apakah benar anda ingin menghapus berita ini?")
                    .setPositiveButton("Hapus", DialogInterface.OnClickListener { dialog, which ->
                        db.collection("tbNews").document(data.idBerita.toString()).delete()
                            .addOnSuccessListener {
                                Toast.makeText(
                                    this@detailNews,
                                    "Berita berhasil di hapus",
                                    Toast.LENGTH_LONG
                                )
                                    .show()
                            }
                        finish()
                    })
                    .setNegativeButton("Batal", DialogInterface.OnClickListener { dialog, which ->

                    })
                    .show()
            }
        })
    }

    override fun onStart() {
        super.onStart()
        addDatatoList()
    }

}