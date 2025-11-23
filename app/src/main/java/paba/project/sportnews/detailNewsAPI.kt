package paba.project.sportnews

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import paba.project.sportnews.apiNews.ArticlesItem

class detailNewsAPI : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_news_api)

        var dataIntent = intent?.getParcelableExtra<ArticlesItem>("detailNews")
        var _tvTitle:TextView = findViewById(R.id.tvTitleDetailNewsAPI)
        var _ivNews:ImageView = findViewById(R.id.ivDetailNewsAPI)
        var _tvDeskripsi:TextView = findViewById(R.id.tvDeskripsiDetailNewsAPI)
        var _btnToSource:Button = findViewById(R.id.btnToSource)
        var _tvSource:TextView = findViewById(R.id.tvSourceDetailNews)


        _tvTitle.setText(dataIntent?.title.toString())
        _tvSource.setText("Source: ${dataIntent?.source?.name.toString()}")
        _tvDeskripsi.setText(dataIntent?.description.toString())

        Glide.with(this@detailNewsAPI)
            .load(dataIntent?.urlToImage.toString())
            .apply(RequestOptions().dontTransform().placeholder(R.drawable.loading_progress))
            .into(_ivNews)

        _btnToSource.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(dataIntent?.url.toString()))
            startActivity(intent)
        }

    }
}