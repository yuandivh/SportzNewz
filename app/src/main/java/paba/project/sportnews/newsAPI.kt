package paba.project.sportnews

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import paba.project.sportnews.apiNews.ArticlesItem
import paba.project.sportnews.apiNews.DcResponseNews
import paba.project.sportnews.apiNews.apiNewsService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class newsAPI : AppCompatActivity() {
    lateinit var _rvNewsAPI:RecyclerView
    private lateinit var adapter:adapterNewsAPI
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news_api)
        _rvNewsAPI = findViewById(R.id.rvNewsAPI)

        getnews()
        initRecyclerView()
    }

    private fun initRecyclerView(){
        adapter = adapterNewsAPI{
            moveActivity(it)
        }
        _rvNewsAPI.layoutManager = LinearLayoutManager(this)
        _rvNewsAPI.adapter = adapter

    }

    private fun moveActivity(news: ArticlesItem) {
        val intent = Intent(this@newsAPI,detailNewsAPI::class.java)
        intent.putExtra("detailNews",news)
        startActivity(intent)
    }

    object apiClientNews{
        const val BASE_URL = "https://newsapi.org/v2/"
        val retrofit: Retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiNews: apiNewsService = retrofit.create(apiNewsService::class.java)
    }

    fun getnews(){
        var call = apiClientNews.apiNews.getNews()
        call.enqueue(object : Callback<DcResponseNews> {
            override fun onResponse(
                call: Call<DcResponseNews>,
                response: Response<DcResponseNews>
            ) {
                if (response.isSuccessful){
                    val isi:List<ArticlesItem> = response.body()?.articles as List<ArticlesItem>
                    adapter.setNews(isi)
                }
            }

            override fun onFailure(call: Call<DcResponseNews>, t: Throwable) {
                t.printStackTrace()
                Log.d("error_news",t.message.toString())
            }
        })
    }
}